---
title: "PP-EVV: Privacy-Preserving Visit Verification"
summary: An IoT prototype that detects home-care visits from ambient sensors without storing or sending raw audio.
tags: [C++, TypeScript, React, PostgreSQL, MQTT, Docker]
status: building
order: 20
---
## What it does

Estimates when a home-care visit starts and ends from ambient sensors. Raw audio is never stored or sent.

The source code is private.

## How it is built

- **Updates:** signed over-the-air updates with staged rollout and rollback. In a 10-device simulation, a faulty release stopped at the first device, which recovered by itself.
- **Delivery:** MQTT over TLS with an offline queue. In simulation, it lost none of 572 events despite 96 injected faults.
- **Portability:** layered C++20 that runs unchanged on Linux and an ESP32-S3 board. On the board it detects visits from a live microphone and radar, and its event log passed a 20-cycle power-cut test. Updates and MQTT do not run on the board yet.
