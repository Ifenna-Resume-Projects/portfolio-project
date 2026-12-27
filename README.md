# Portfolio

My portfolio site: projects, experience and build notes. A React front end reads from a Spring Boot API, which loads its content from Markdown files in this repo. There is no database.

**Live:** <https://portfolio-project.ifennaekwunife73.workers.dev>

| Part | Technology |
|---|---|
| `web/` | React, TypeScript, Vite |
| `api/` | Java 21, Spring Boot |
| `content/` | Markdown and YAML: everything shown on the site |
| Hosting | Cloudflare Workers static assets, rebuilt on every merge to `main` |

## How it works

```mermaid
flowchart LR
  content["content/<br/>Markdown"] --> api["Spring Boot API"]
  api -->|"build: save responses as JSON"| site["Static site"]
  web["React app"] --> site
  site --> worker["Cloudflare Worker"]
```

1. At startup the API reads every file in `content/`. If a required field is missing or a value is invalid, it stops and names the file.
2. In development, React calls the running API through Vite's proxy.
3. For publishing, `scripts/build-static.sh` starts the API once, saves each response as a JSON file and puts it beside the React build. Visitors get plain files, so no server has to wake up. [Why](docs/decisions/001-static-snapshot.md)

## Run it locally

You need JDK 21 and Node 22.22.2 or newer (`nvm install` picks the version in `.nvmrc`). Use two terminals:

```bash
cd api && ./gradlew bootRun
```

```bash
cd web && npm install && npm run dev
```

Open <http://localhost:5173>.

## Test it

```bash
cd api && ./gradlew test
cd web && npm run lint && npm test
```

To build exactly what gets published, run `scripts/build-static.sh` (also needs `curl`). To run everything as one live app:

```bash
docker build -t portfolio . && docker run --rm -p 8080:8080 portfolio
```

## API

| Path | Returns |
|---|---|
| `GET /api/navigation` | Nav bar links, in display order |
| `GET /api/profile` | Bio, links, skills, experience and education |
| `GET /api/projects?tag=` | Project summaries, optionally limited to one tag |
| `GET /api/projects/{slug}` | One project with its Markdown body, or 404 |
| `GET /api/projects/{slug}/journal` | That project's journal, newest first, or 404 |
| `GET /api/journal` | Every journal entry, newest first |

## How it was built

Each feature follows the same path, starting with the nav bar:

1. **Contract:** agree the path, the JSON and the errors.
2. **Back end:** a record for the data, a service for the rules and a controller for HTTP.
3. **Front end:** a type, a hook that tracks loading and errors, and a component.
4. **Checks:** test success, loading and failure.

More on each side: [api/README.md](api/README.md) and [web/README.md](web/README.md).

## Update it

Adding a project means adding one Markdown file and merging a pull request. The [owner's guide](docs/README.md) covers that, resume placement and [hosting setup](docs/deploy.md).
