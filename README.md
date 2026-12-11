# SafeSignal IDEATHON Prototype — Team 79

## Features
- SOS form with unique User ID, village, emergency category and GPS/manual location.
- Rescue dashboard with unique incident IDs, responder assignment and status updates.
- Online, Local Radio and Store/no-route simulation modes.
- Browser localStorage queue and retry after selecting an available route.
- Browser GPS permission support.
- Solar-assisted relay and LoRa message-flow concept display.

## Technology
Frontend: HTML, CSS, JavaScript. Backend: Java 17 + Spring Boot REST API.
Demo storage: Java in-memory map and browser localStorage.

## Run
Install Java 17+ and Maven 3.8+. In this folder run:
`mvn spring-boot:run`
Then open `http://localhost:8080`.

## API
- GET `/api/health`
- GET `/api/incidents`
- POST `/api/incidents`
- PUT `/api/incidents/{id}`

Example POST body:
`{"userId":"USER-1004","village":"Village C","category":"Medical assistance","location":"GPS: 10.72, 78.69","details":"Urgent help","mode":"LOCAL RADIO"}`

## Limitations
This is a software simulation. Local Radio mode does not transmit LoRa packets; it sends data to the web backend to demonstrate the dashboard. Store mode queues messages in browser localStorage, not gateway storage. Java incidents are held in memory and reset when the server restarts. This project is not connected to ESP32, LoRa, GPS hardware, OLED, buzzer, SD card, solar charger or a real rescue service. A physical prototype requires implementing and testing radio packets, relay forwarding, gateway acknowledgements, duplicate protection, local alerts, central sync, power management and radio compliance. Do not use as an emergency service.
