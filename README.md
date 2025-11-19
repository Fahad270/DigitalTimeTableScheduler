# Digital Time Table Scheduler

A Java-based Digital Timetable Scheduler that uses a simple UI with a button panel and a TableView to manage, view, and update timetable data.  
The application is connected to a MySQL database consisting of 6 tables storing all class, subject, teacher, room, and timetable information.

---

## 🚀 Features

- JavaFX UI with a Pane containing:
  - A main button (for operations like load/generate)
  - A TableView displaying timetable data
- MySQL database integration (6 tables)
- Stores all timetable-related data:
  - Teachers
  - Subjects
  - Classes
  - Rooms
  - Timeslots
  - Generated Timetable
- Automatically loads and displays data from the database
- Clean object-oriented structure

---

## 🏗️ Tech Stack

- **Java (Core Java, OOP)**
- **JavaFX** for UI
- **MySQL** for database
- **JDBC** for DB connectivity

---

## 📂 Database Structure (6 Tables)

1. `teachers`
2. `subjects`
3. `classes`
4. `rooms`
5. `timeslots`
6. `timetable`

Each table handles different parts of the scheduling system.

---

## ▶️ How to Run

1. Install **Java (JDK 17 or above)**  
2. Install **MySQL Server**
3. Import the database tables using your `.sql` file  
4. Update your DB credentials in `config.properties`  
5. Add MySQL Connector JAR to `lib/`  
6. Run the main file:

## Team Members
Hamzah Shaikh - Frontend.
Bushra Sayed - Frontend.
Fahad Syed - Backend .

