---
title: Workout Tracker
summary: An offline-first workout logger that saves sets on the device and syncs when the connection returns.
tags: [Java, Spring Boot, PostgreSQL, React, TypeScript, Docker]
status: shipped
order: 10
links:
  - { label: Live app, url: "https://workout-tracker-application.ifennaekwunife73.workers.dev" }
  - { label: Code, url: "https://github.com/Ifenna-Resume-Projects/Workout-Tracker-Application" }
---
## What it does

Workouts are logged on the device with no connection needed, then synced to the server once one is available. The app is deployed on Render, Neon and Cloudflare.

## How it is built

- **Sync:** version-based conflict detection, per-user change feeds and idempotent requests.
- **Design:** business rules are kept free of any framework, and automated architecture tests enforce it.
- **Security:** JWTs, rotating refresh tokens, Argon2 password hashing and sign-in rate limiting.
- **Testing:** about 250 unit, architecture, integration (Testcontainers) and UI tests, run in CI on every pull request.
