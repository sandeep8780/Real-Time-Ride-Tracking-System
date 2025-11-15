 RideX – Real-Time Ride Tracking System

A production-grade Uber-like microservices project with Kafka, Redis, WebSockets & Docker.

📌 Overview

RideX is a distributed real-time ride tracking system built using:

Java Spring Boot Microservices

Kafka (driver location streaming)

Redis (fast caching, optional GEO search)

WebSocket (STOMP + SockJS) for live driver tracking

PostgreSQL (data storage)

Docker & Docker Compose (full system orchestration)

Frontend with ExpressJS + HTML/CSS + WebSocket Client

This project is built exactly like Uber, Ola, Swiggy backend architecture.


🏗 Project Architecture
                              ┌──────────────────────┐
                              │     Frontend (3000)  │
                              │ WebSocket Client     │
                              └───────────▲──────────┘
                                          │
                               Live Driver Location
                                          │
                    ┌─────────────────────┴─────────────────────┐
                    │        Location Service (8083)            │
                    │  Kafka Consumer → WebSocket Broadcaster   │
                    └─────────────────────▲─────────────────────┘
                                          │
                                          │ Kafka Topic: driver-location
                                          │
 ┌────────────────────────┐      ┌────────┴────────┐      ┌────────────────────────┐
 │  Driver Service (8082) │      │   Kafka Broker   │      │  Zookeeper (2181)      │
 │ REST → Kafka Producer  │      │      (9092)      │      │ Coordination service    │
 └────────────────────────┘      └──────────────────┘      └────────────────────────┘

┌────────────────────────┐      ┌────────────────────────┐
│ Ride Service (8084)    │      │ Auth Service (8081)     │
│ Ride creation & logic  │      │ User login/registration │
└────────────────────────┘      └────────────────────────┘

                  ┌──────────────────────────────┐
                  │ PostgreSQL (5432)            │
                  │ Persistent ride & user data  │
                  └──────────────────────────────┘

                  ┌──────────────────────────────┐
                  │ Redis (6379)                 │
                  │ Fast caching & sessions      │
                  └──────────────────────────────┘


🧩 Modules & Ports
| Service              | Description                          | Port |
| -------------------- | ------------------------------------ | ---- |
| **Auth Service**     | User login / registration            | 8081 |
| **Driver Service**   | Driver sends location → Kafka        | 8082 |
| **Location Service** | Kafka Consumer → WebSocket Broadcast | 8083 |
| **Ride Service**     | Ride creation logic                  | 8084 |
| **Frontend**         | Web UI (Express + HTML/CSS)          | 3000 |
| **Kafka**            | Event streaming                      | 9092 |
| **Zookeeper**        | Kafka coordination                   | 2181 |
| **Redis**            | Cache (optional GEO)                 | 6379 |
| **Postgres**         | Ride & user DB                       | 5432 |



🛠 Tech Stack
Backend
Java 21
Spring Boot 3
Spring Web
Spring Kafka
Spring WebSocket (STOMP)
Redis

   Frontend
ExpressJS server
HTML / CSS
SockJS client
StompJS

  DevOps
  Docker
Docker Compose
Multi-container orchestration

DataBase
PostgreSQL


How to Run the Project (Simple Steps)
✅ 1. Install Docker Desktop
https://www.docker.com/products/docker-desktop/

✅ 2. Start all services
Open terminal in project folder: docker-compose up --build

Docker will start:

✔ Kafka
✔ Zookeeper
✔ Redis
✔ Postgres
✔ Frontend UI

✅ 3. Open the frontend
 http://localhost:3000

 Ride Frontend – Driver Locations
Connecting...


✅ 4. Test real-time tracking
Send driver location using Postman: POST http://localhost:8082/api/driver/location

Body:{
  "driverId": "driver-1",
  "lat": 12.9716,
  "lon": 77.5946,
  "ts": 16912345
}

Immediately on frontend:
Connected. Subscribing...
{ driverId: 'driver-1', lat: 12.97, lon: 77.59, ts: ... }


📡 How it Works (Flow)

1️⃣ Driver sends GPS → Driver Service
2️⃣ Driver Service sends event to Kafka topic driver-location
3️⃣ Location Service consumes the Kafka event
4️⃣ Location Service broadcasts to WebSocket topic /topic/driver-location
5️⃣ Frontend receives message in real-time and displays it.


📁 Project Folder Structure
uber_full_project/
│── auth-service/
│── driver-service/
│── location-service/
│── ride-service/
│── frontend/
│   ├── server.js
│   ├── package.json
│   └── public/
│       ├── index.html
│       ├── services.html
│       ├── styles.css
│── docker-compose.yml
│── README.md


Features Implemented

✔ Event-driven microservices
✔ Kafka-based location streaming
✔ WebSocket real-time updates
✔ Modern frontend UI
✔ Clean service separation
✔ Containerized with Docker
✔ Scalable architecture

Author
Sandeep (RideX Developer)
Full-stack | Microservices | Kafka | Docker | Android | MERN & Java
