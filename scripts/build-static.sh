#!/usr/bin/env bash
# Builds the whole site as static files in web/dist.
# It runs the API once and saves each response, so the published site needs no server.
# Needs: JDK 21, Node (see .nvmrc) with web/ packages installed, and curl.
set -euo pipefail
cd "$(dirname "$0")/.."

port="${EXPORT_PORT:-18080}"
base="http://localhost:$port"
out=web/dist/api

(cd api && ./gradlew --quiet bootJar)
(cd web && VITE_STATIC_API=true npm run build)

if curl -s -o /dev/null "$base"; then
  echo "Port $port is already in use. Set EXPORT_PORT to another one." >&2
  exit 1
fi

log="$(mktemp)"
PORT="$port" "${JAVA_HOME:+$JAVA_HOME/bin/}java" -jar api/build/libs/portfolio-0.0.1-SNAPSHOT.jar >"$log" 2>&1 &
server=$!
trap 'kill "$server" 2>/dev/null || true; rm -f "$log"' EXIT

for _ in $(seq 60); do
  curl -sf -o /dev/null "$base/actuator/health" && break
  if ! kill -0 "$server" 2>/dev/null; then break; fi
  sleep 0.5
done
if ! curl -sf -o /dev/null "$base/actuator/health"; then
  echo "The API did not start:" >&2
  cat "$log" >&2
  exit 1
fi

save() {
  mkdir -p "$(dirname "$out/$1")"
  curl -sSf "$base/api/$1" -o "$out/$1.json"
}

save navigation
save profile
save projects
save journal
node -e 'JSON.parse(require("fs").readFileSync(process.argv[1])).forEach((p) => console.log(p.slug))' \
  "$out/projects.json" | while read -r slug; do
  save "projects/$slug"
  save "projects/$slug/journal"
done

echo "Static site ready in web/dist"
