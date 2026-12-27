# Hosting

The site is a **Cloudflare Worker** connected to this repo, on the free plan. The Worker only serves static files. Every merge to `main` rebuilds and publishes it. The reasons are in [decision 1](decisions/001-static-snapshot.md).

## Values you need

| Setting | Value |
|---|---|
| Git account | `Ifenna-Resume-Projects` |
| Repository | `portfolio-project` |
| Worker / project name | `portfolio-project` (must match `name` in `wrangler.jsonc`) |
| Production branch | `main` |
| Root directory | `/` (leave the default) |
| Build command | `scripts/cloudflare-build.sh` |
| Deploy command | `npx wrangler deploy` (the default) |
| Preview builds for other branches | Off. CI already checks every pull request |
| Build variables and secrets | None |
| API token | Leave the default. Cloudflare creates one |

The site needs no database, API address or GitHub secrets. Cloudflare reads the Node version from `.nvmrc`, and the build command downloads JDK 21.

## Create the Worker

1. Open **Workers & Pages** in the [Cloudflare dashboard](https://dash.cloudflare.com/?to=/:account/workers-and-pages).
2. Select **Create application**, then **GitHub**.
3. Choose `portfolio-project`. If it is not listed, see below.
4. Enter the values from the table and select **Save and Deploy**. If the Worker already exists, they are under its **Settings** → **Builds**.
5. When the build finishes, open the address shown on the Worker's page: `https://portfolio-project.<account>.workers.dev`.

**Repository not listed?** Cloudflare's GitHub app may be limited to certain repos. On GitHub, open the `Ifenna-Resume-Projects` organization → **Settings** → **GitHub Apps** → **Cloudflare Workers and Pages** → **Configure**, add `portfolio-project`, save and reload the Cloudflare page.

## Check it

- The home page shows your projects.
- Refreshing a project page, such as `/projects/portfolio`, still works.
- `/projects/nope` shows "Page not found".

## If the build fails

| Log says | Fix |
|---|---|
| `web/dist` does not exist | The build command is missing. Set it to `scripts/cloudflare-build.sh` |
| The Worker name does not match | Make the dashboard name and `name` in `wrangler.jsonc` the same |
| `scripts/cloudflare-build.sh` not found | Set the root directory back to `/` |
| The API did not start | A content file is invalid. The log names the file and field |

## Custom domain (optional, not free)

On the Worker, open **Settings** → **Domains & Routes** and add a domain you own.

## Running the live API instead

The `Dockerfile` builds one app containing the API and the site. On Render: **New → Web Service**, choose this repo, keep **Docker** as the language and pick the **Free** plan. Set the health check path to `/actuator/health`. No environment variables are needed.
