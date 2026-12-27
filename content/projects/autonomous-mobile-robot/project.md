---
title: Autonomous Mobile Robot
summary: A simulated robot that maps a room, localizes itself and patrols autonomously.
tags: [C++, ROS 2, Nav2, Gazebo]
status: shipped
order: 30
links:
  - { label: Code, url: "https://github.com/Ifenna-Resume-Projects/Autonomous-Robot" }
---
## What it does

Maps, localizes and patrols on its own in simulation, reaching 6 of 6 waypoints per lap.

## How it is built

- **Obstacle detection:** fuses LiDAR and depth-camera data to detect a tabletop whose edge LiDAR alone missed.
- **Localization:** fuses odometry and IMU data with an extended Kalman filter, cutting position error from 0.45 m to 3 mm in a simulated wheel-slip test.
- **Reliability:** fixed an action-client deadlock and added a regression test to a 124-test suite, run in CI on every pull request.
