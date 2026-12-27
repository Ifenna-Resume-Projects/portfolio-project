---
title: "PP-EVV: Privacy-Preserving Visit Verification"
summary: An IoT prototype that detects home-care visits from simulated sensor data without sending raw audio.
tags: [C++, TypeScript, React, PostgreSQL, MQTT, Docker]
status: building
order: 20
---
## What it does

Estimates when a home-care visit starts and ends from simulated sensor data. Raw audio is never sent.

## How it is built

- **Updates:** signed over-the-air updates with staged rollout and rollback. In a 10-device simulation, a faulty release stopped at the first device, which recovered by itself.
- **Delivery:** MQTT over TLS with an offline queue. It lost none of 572 events despite 96 injected faults.
- **Portability:** layered C++20 that runs on Linux and compiles unchanged for the ESP32-S3, where it passes an emulator self-test.
