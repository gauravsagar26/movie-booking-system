# Movie Booking API

Simple Spring Boot REST API for theatre discovery, show listing, seat availability, and seat locking.

## Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- H2 in-memory database
- Lombok

## Prerequisites
- JDK 17+
- Maven 3.8+

## Run the Application
```bash
mvn spring-boot:run
```

Application runs on:
- `http://localhost:8080`

H2 Console:
- `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (empty)

## Base URL
`http://localhost:8080`

## API Details

### 1) Get Theatres by City
- **Method:** `GET`
- **Endpoint:** `/theatres`
- **Query Params:**
  - `city` (String, required)

Example:
```http
GET /theatres?city=Bangalore
```

CURL:
```
curl --location 'http://localhost:8080/theatres?city=Bangalore'
```

Sample success response (200):
```json
[
  {
    "id": 1,
    "name": "PVR Forum",
    "city": "Bangalore"
  },
  {
    "id": 2,
    "name": "INOX Garuda",
    "city": "Bangalore"
  }
]
```

---

### 2) Get Shows by Theatre and Date
- **Method:** `GET`
- **Endpoint:** `/shows`
- **Query Params:**
  - `theatreId` (Long, required)
  - `date` (String, required, format: `yyyy-MM-dd`)

CURL:
```
curl --location 'http://localhost:8080/shows?theatreId=1&date=2026-04-15'
```

Example:
```http
GET /shows?theatreId=1&date=2026-04-15
```

Sample success response (200):
```json
[
  {
    "id": 1,
    "movie": {
      "id": 1,
      "name": "Avengers",
      "language": "English",
      "genre": "Action"
    },
    "theatre": {
      "id": 1,
      "name": "PVR Forum",
      "city": "Bangalore"
    },
    "showTime": "2026-04-15T10:00:00"
  },
  {
    "id": 2,
    "movie": {
      "id": 1,
      "name": "Avengers",
      "language": "English",
      "genre": "Action"
    },
    "theatre": {
      "id": 1,
      "name": "PVR Forum",
      "city": "Bangalore"
    },
    "showTime": "2026-04-15T18:00:00"
  }
]
```

---

### 3) Get Available Seats for a Show
- **Method:** `GET`
- **Endpoint:** `/shows/{showId}/seats`
- **Path Params:**
  - `showId` (Long, required)

Example:
```http
GET /shows/1/seats
```
CURL
```
curl --location 'http://localhost:8080/shows/1/seats'
```

Sample success response (200):
```json
[
  {
    "id": 1,
    "showId": 1,
    "seatNumber": "A1",
    "booked": false
  },
  {
    "id": 2,
    "showId": 1,
    "seatNumber": "A2",
    "booked": false
  }
]
```

---

### 4) Lock Seats
- **Method:** `POST`
- **Endpoint:** `/seats/lock`
- **Content-Type:** `application/json`
- **Request Body:**
  - `showId` (Long, required)
  - `seatIds` (List<Long>, required)
  - `userId` (Long, required)

Example request:
```http
POST /seats/lock
Content-Type: application/json
```

```json
{
  "showId": 1,
  "seatIds": [1, 2],
  "userId": 101
}
```

Sample success response (200):
```text
Seats locked successfully
```

## Seed Data
Initial data is available in `src/main/resources/data.sql`:
- 3 theatres
- 3 movies
- 7 shows
- 21 seats

## Current Scope
- Implemented: theatre listing, show listing, available seats, seat locking.
- Not yet exposed as API in current controller: booking confirmation endpoint.
