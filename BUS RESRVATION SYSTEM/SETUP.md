# Bus Reservation System - SETUP GUIDE

## Quick Start Guide

### Step 1: Prerequisites
✅ Java JDK 11+
✅ MySQL Server
✅ Maven

### Step 2: Database Setup

1. Open MySQL Command Line:
```
mysql -u root -p
```

2. Run the SQL script from `database/bus_reservation_db.sql`

### Step 3: Configure Connection

Edit `src/main/java/com/busreservation/util/DatabaseConnection.java`

Update these values:
```java
private static final String USERNAME = "root";
private static final String PASSWORD = "your_password";
```

### Step 4: Build & Run

```
mvn clean install
mvn exec:java -Dexec.mainClass="com.busreservation.gui.LoginFrame"
```

## Login Credentials (After running SQL)

Default users created in database:
- Username: test1 | Password: password123
- Username: test2 | Password: password123

Or create a new account using Sign Up.

## Sample Buses Added

The database includes 5 sample buses:
1. New York → Boston
2. New York → Philadelphia
3. Boston → Washington DC
4. Philadelphia → New York
5. Boston → New York

## Features

### 🔐 Authentication
- Secure login/signup
- Email and username uniqueness validation
- Password encryption

### 🚌 Bus Management
- Search buses by route
- View real-time seat availability
- Filter by source/destination

### 📅 Booking System
- Book multiple seats
- Automatic fare calculation
- Instant confirmation

### 📋 Reservation Management
- View all bookings
- Cancel reservations
- Automatic refunds (seat releases)

## Troubleshooting

**Database Connection Failed?**
- Ensure MySQL is running
- Check hostname, port, username, password
- Verify database was created

**GUI Not Appearing?**
- Ensure Java is installed correctly
- Check Maven dependencies are downloaded
- Run: `mvn dependency:resolve`

**Port Already in Use?**
- MySQL default port: 3306
- Change port in DatabaseConnection.java if needed

## File Structure

```
src/
├── main/java/com/busreservation/
│   ├── BusReservationApp.java (Main entry point)
│   ├── gui/
│   │   └── [All GUI Frames]
│   ├── model/
│   │   └── [Data models]
│   ├── dao/
│   │   └── [Database operations]
│   └── util/
│       └── DatabaseConnection.java
database/
└── bus_reservation_db.sql
```

## Contact & Support

For issues or questions, refer to README.md for detailed documentation.

Good luck! 🎉
