# 1. Publish a static snapshot of the API

**Decided:** 2026-12-27

## Problem

The site should be free to host and quick to open. Static hosts are free but cannot run Spring Boot. Free servers can, but they sleep when idle, so a visitor may wait for the app to start.

## Options

| Option | For | Against |
|---|---|---|
| **Cloudflare Pages + saved API responses** | Always fast, short address, works with a private repo | The public site does not call a running server |
| GitHub Pages + saved API responses | No extra account | Needs a public repo on the free plan, longer address, and refreshed pages return a 404 status |
| Render, one live app | The API really runs | Free services sleep when idle |

## Decision

Use Cloudflare Pages. The content changes only when something is committed, so each response can be saved at build time without going stale. `scripts/build-static.sh` starts the API, saves its responses as JSON and adds them to the React build.

The Dockerfile keeps the single live app from the original design available.

## Consequences

- `?tag=` works on a running API but not on the static site, so the projects page filters in the browser.
- Anything that needs a live server, such as a contact form, would need another host.
