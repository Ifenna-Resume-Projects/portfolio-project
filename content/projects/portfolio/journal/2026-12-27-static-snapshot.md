---
title: Hosting without a sleeping server
---
Free servers usually go to sleep when nobody is using them, so the first visitor waits for the app to start. That is a poor first impression for a portfolio.

The content only changes when a commit is made, so the API does not need to be running for visitors. The deploy job starts Spring Boot, saves each response as a JSON file, and publishes those files with the React build. A Dockerfile still packages both as one live app when a running API is wanted.
