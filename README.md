# Bus Reservation System - Java Swing & MySQL

This is a complete Bus Reservation System built with Java Swing (GUI) and MySQL Database with JDBC connectivity.

## Features

✅ **User Authentication**
- Sign Up / Registration
- Login with username and password
- Input validation

✅ **Bus Search & Booking**
- Search buses by source and destination
- View bus details (departure time, fare, available seats)
- Book buses with multiple seats

✅ **Reservation Management**
- View your bookings
- Cancel bookings
- Real-time seat availability updates

✅ **User-Friendly GUI**
- Java Swing interface
- Easy navigation
- Error handling and validation

## Prerequisites

- **Java JDK 11** or higher
- **MySQL Server** (running)
- **Maven** (for building)
- **MySQL JDBC Driver** (included in pom.xml)

## Setup Instructions

### 1. Create Database

Open MySQL Command Line or MySQL Workbench and run:

```bash
mysql -u root -p
```

Then execute the SQL script:

```bash
SOURCE C:\path\to\database\bus_reservation_db.sql
```

Or copy and paste the contents of `database/bus_reservation_db.sql` in MySQL.

### 2. Update Database Connection

Edit `src/main/java/com/busreservation/util/DatabaseConnection.java`:

```java
private static final String HOST = "localhost";
private static final String PORT = "3306";
private static final String DATABASE = "bus_reservation_db";
private static final String USERNAME = "root";
private static final String PASSWORD = ""; // Add your MySQL password if needed
```

### 3. Build the Project

Navigate to project directory and run:

```bash
mvn clean install
```

### 4. Run the Application

```bash
mvn exec:java -Dexec.mainClass="com.busreservation.gui.LoginFrame"
```

Or compile and run:

```bash
javac -cp "target/classes:target/dependency/*" src/main/java/com/busreservation/gui/LoginFrame.java
java -cp "target/classes:target/dependency/*" com.busreservation.gui.LoginFrame
```

## Project Structure

```
BusReservationSystem/
├── pom.xml
├── database/
│   └── bus_reservation_db.sql
└── src/main/java/com/busreservation/
    ├── gui/
    │   ├── LoginFrame.java
    │   ├── SignUpFrame.java
    │   ├── DashboardFrame.java
    │   ├── SearchBusFrame.java
    │   ├── BookingFrame.java
    │   └── MyBookingsFrame.java
    ├── model/
    │   ├── User.java
    │   ├── Bus.java
    │   └── Reservation.java
    ├── dao/
    │   ├── UserDAO.java
    │   ├── BusDAO.java
    │   └── ReservationDAO.java
    └── util/
        └── DatabaseConnection.java
```

## Database Schema

### Users Table
- user_id (Primary Key)
- full_name
- email (Unique)
- phone
- username (Unique)
- password
- created_at (Timestamp)

### Buses Table
- bus_id (Primary Key)
- bus_name
- bus_number (Unique)
- source
- destination
- departure_time
- arrival_time
- total_seats
- available_seats
- fare
- bus_type

### Reservations Table
- reservation_id (Primary Key)
- user_id (Foreign Key)
- bus_id (Foreign Key)
- reservation_date
- number_of_seats
- total_fare
- seat_numbers
- status

## How to Use

1. **Start the Application**
   - Run the application and login screen appears

2. **Create Account**
   - Click "Sign Up"
   - Fill in all details
   - Click "Sign Up" button

3. **Login**
   - Enter your username and password
   - Click "Login"

4. **Dashboard**
   - View options: Search Buses, My Bookings, About, Logout

5. **Search & Book**
   - Select source and destination
   - Click "Search"
   - Select a bus and click "Book Selected"
   - Enter number of seats and confirm booking

6. **Manage Bookings**
   - Click "My Bookings"
   - View all your reservations
   - Cancel any booking if needed

## Default Test Users

After running the SQL script, you can login with:

```
Username: test1
Password: password123

Email: test1@example.com
```

Or create a new account using signup.

## Troubleshooting

**Connection Error**
- Ensure MySQL is running
- Check database credentials in DatabaseConnection.java
- Verify database and tables are created

**ClassNotFoundException**
- Run `mvn clean install` to download dependencies
- Ensure MySQL JDBC driver is in classpath

**Build Issues**
- Use Java 11 or higher
- Ensure Maven is installed and in PATH
- Run `mvn clean` before rebuilding

## Dependencies

- mysql-connector-java: 8.0.33 (MySQL JDBC Driver)
- Java Swing (Built-in)

## Author

Bus Reservation System v1.0

## License

This project is free to use and modify for educational purposes.

## Future Enhancements

- Add Admin panel for managing buses
- Implement payment gateway
- Email confirmation for bookings
- SMS notifications
- User profile management
- Advanced search filters
- Rating and review system
- Multiple payment options
