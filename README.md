# Distributed Real-Time Messaging Engine

## Executive Summary
An asynchronous, event-driven messaging engine utilizing Spring WebFlux and Netty to handle high-concurrency client connections without thread-blocking. Eliminated single-point-of-failure bottlenecks by engineering a horizontally scalable architecture, integrating Cloud Redis Pub/Sub to instantly synchronize application state and route messages across distributed server nodes.

## System Architecture
The system moves away from traditional synchronous API polling in favor of a persistent, full-duplex event loop.
* **Edge Layer:** Spring WebFlux (Netty) handling lightweight, persistent WebSocket connections.
* **State & Routing:** Cloud Redis (Pub/Sub) acting as a high-speed message broker to broadcast events across multiple independent server instances.
* **Concurrency Model:** Project Reactor (Mono/Flux) ensuring end-to-end non-blocking data streams.

## Core Technologies
* **Language:** Java 21
* **Framework:** Spring Boot 3.x, Spring WebFlux
* **Caching & Messaging:** Redis, Spring Data Reactive Redis
* **Protocols:** WebSockets

## How to Run Locally
1. Clone the repository.
2. Create a free Serverless Redis database on [Upstash](https://upstash.com/).
3. Add your Upstash credentials to `src/main/resources/application.properties`:
   ```properties
   spring.data.redis.host=YOUR_UPSTASH_ENDPOINT
   spring.data.redis.port=6379
   spring.data.redis.password=YOUR_UPSTASH_PASSWORD
   spring.data.redis.ssl.enabled=true
   ```
4. Run `RealtimeEngineApplication.java`.
5. Open the `index.html` file in multiple browser windows to test distributed real-time messaging.