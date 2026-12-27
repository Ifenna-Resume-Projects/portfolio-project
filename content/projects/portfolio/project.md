---
title: Portfolio
summary: This site. A React front end and a Spring Boot API that reads its content from Markdown files.
tags: [Java, Spring Boot, React, TypeScript, Docker]
status: shipped
order: 40
links:
  - { label: Live site, url: "https://portfolio-project.ifennaekwunife73.workers.dev" }
  - { label: Code, url: "https://github.com/Ifenna-Resume-Projects/portfolio-project" }
---
## What it does

Shows my projects and build notes. There is no database or admin login: publishing something new is a Git commit.

## How it is built

- **API:** Spring Boot loads the Markdown at startup and refuses to start if a file is missing a required field.
- **Front end:** React and TypeScript, with loading and error states for each request.
- **Hosting:** the build runs the API and saves its responses as JSON, so the published site is static and has no server to wake up.
