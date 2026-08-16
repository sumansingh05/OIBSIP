# Online Reservation System

A desktop reservation system with a Swing GUI and a SQLite database backend,
written in Java.

## Description
This application lets a user log in and book or cancel train reservations. Bookings
generate a unique 10-digit PNR. All data is persisted in a local SQLite database
(`reservations.db`) that is created and seeded automatically on first launch.

## Features
- **Login screen** — username / password authentication (demo: `admin` / `admin123`).
- **Dashboard** — access to Booking and Cancellation.
- **Book Reservation** — capture passenger name, train number, train name
  (auto-looked-up from the train list), class type, date of journey, source and
  destination stations; generates a unique PNR.
- **Cancel Reservation** — fetch booking details by PNR and confirm cancellation.
- **Persistence** — SQLite storage; trains and the admin user are seeded on first run.

## Technologies
- Java 17
- Java Swing (GUI)
- SQLite via `sqlite-jdbc` (driver bundled in `lib/`)

## Demo credentials
- **Username:** `admin`
- **Password:** `admin123`

Seeded trains: Rajdhani Express (101), Shatabdi Express (102), Vande Bharat (103),
Intercity Express (104), Duronto Express (105).

## How to run
From this folder:
```bash
javac -cp "lib/sqlite-jdbc-3.53.2.1.jar" *.java
java -cp "lib/sqlite-jdbc-3.53.2.1.jar;." Main
```
> On Windows the classpath separator is `;`. On macOS/Linux use `:`
> (e.g. `java -cp "lib/sqlite-jdbc-3.53.2.1.jar:." Main`).

The database file `reservations.db` is created automatically on first launch
(it is git-ignored).

## Project structure
| File                  | Responsibility                                         |
|-----------------------|--------------------------------------------------------|
| `Main.java`           | Entry point; login frame and dashboard navigation.      |
| `Database.java`       | SQLite connection, schema, seeding, and CRUD queries.  |
| `Reservation.java`    | Model representing a single reservation.                |
| `ReservationForm.java`| "Book Reservation" dialog.                             |
| `CancellationForm.java`| "Cancel Reservation" dialog (PNR lookup).             |
| `TestUi.java`         | Optional standalone UI test helper.                     |
| `lib/sqlite-jdbc-3.53.2.1.jar` | SQLite JDBC driver.                            |
