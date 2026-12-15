# Simple Hotel System

A terminal-based hotel management system written in Java.

## Features

- Register rooms (number + type: simple, standard, luxury, exotic)
- List rooms with availability
- Reserve and cancel bookings

## Roadmap
[ ] Room and stay pricing
[ ] Guest registration
[ ] Data export (JSON / SQL)
[ ] Graphical interface

## Getting Started

**Prerequisite:** JDK 17+

From the `hotel/src/` directory:

```bash
javac -d ../out application/Program.java entities/Room.java utils/Hotel.java
java -cp ../out application.Program   
