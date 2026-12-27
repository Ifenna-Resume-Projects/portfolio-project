#!/usr/bin/env bash
# The build command for Cloudflare Workers Builds, whose machines have Node but no JDK 21.
set -euo pipefail
cd "$(dirname "$0")/.."

jdk="$(mktemp -d)"
trap 'rm -rf "$jdk"' EXIT
api="https://api.adoptium.net/v3/assets/latest/21/hotspot?os=linux&architecture=x64&image_type=jdk&vendor=eclipse"

echo "Downloading JDK 21"
curl -fsSL --retry 3 "$api" -o "$jdk/release.json"
read -r url checksum < <(node -p '
  const { link, checksum } = JSON.parse(require("fs").readFileSync(process.argv[1]))[0].binary.package
  link + " " + checksum
' "$jdk/release.json")
curl -fsSL --retry 3 "$url" -o "$jdk/jdk.tar.gz"
echo "$checksum  $jdk/jdk.tar.gz" | sha256sum --check --quiet
mkdir "$jdk/home"
tar -xzf "$jdk/jdk.tar.gz" -C "$jdk/home" --strip-components=1
export JAVA_HOME="$jdk/home" PATH="$jdk/home/bin:$PATH"

(cd web && npm ci)
scripts/build-static.sh
