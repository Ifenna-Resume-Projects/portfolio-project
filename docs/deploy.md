# Hosting

The site goes on **Cloudflare Pages**, which is free. Every merge to `main` rebuilds and publishes it. The reasons are in [decision 1](decisions/001-static-snapshot.md).

## What you need

| Value | Where to get it | Where it goes |
|---|---|---|
| Account ID | [Cloudflare dashboard](https://dash.cloudflare.com) → **Workers & Pages** → **Account ID** | GitHub secret `CLOUDFLARE_ACCOUNT_ID` |
| API token | [API Tokens](https://dash.cloudflare.com/profile/api-tokens) → **Create Token** → **Create Custom Token** | GitHub secret `CLOUDFLARE_API_TOKEN` |
| Project name (optional) | You choose it. The default is `ifenna-ekwunife` | GitHub variable `CLOUDFLARE_PAGES_PROJECT` |

Give the token one permission: **Account → Cloudflare Pages → Edit**, limited to your account. Cloudflare shows it only once.

## First deployment

Run these from the project folder. The first two ask for the value, so it stays out of your shell history. Never put the token in a file in this repo.

```bash
gh secret set CLOUDFLARE_ACCOUNT_ID
gh secret set CLOUDFLARE_API_TOKEN
gh workflow run deploy.yml
gh run watch
```

The end of the log shows the address, normally `https://ifenna-ekwunife.pages.dev`. If that name is taken, Cloudflare adds a few characters to it. To choose another name:

```bash
gh variable set CLOUDFLARE_PAGES_PROJECT --body "another-name"
```

Until both secrets exist, the Deploy workflow finishes with a warning and publishes nothing.

## Custom domain (optional, not free)

In Cloudflare, open the Pages project → **Custom domains** and add a domain you own.

## Running the live API instead

The `Dockerfile` builds one app containing the API and the site. On Render: **New → Web Service**, choose this repo, keep **Docker** as the language and pick the **Free** plan. Set the health check path to `/actuator/health`. No environment variables are needed.
