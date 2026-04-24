import sqlite3
import os
from datetime import datetime

# Database file path
DB_PATH = "bus_reservation.db"

def create_database():
    """Create SQLite database with all tables"""
    
    # Remove old database if exists
    if os.path.exists(DB_PATH):
        os.remove(DB_PATH)
        print(f"✓ Removed old database")
    
    # Connect to database (creates it if not exists)
    conn = sqlite3.connect(DB_PATH)
    cursor = conn.cursor()
    
    print("Creating tables...")
    
    # Create Users table
    cursor.execute('''
        CREATE TABLE users (
            user_id INTEGER PRIMARY KEY AUTOINCREMENT,
            full_name TEXT NOT NULL,
            email TEXT UNIQUE NOT NULL,
            phone TEXT NOT NULL,
            username TEXT UNIQUE NOT NULL,
            password TEXT NOT NULL,
            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        )
    ''')
    print("✓ Users table created")
    
    # Create Buses table
    cursor.execute('''
        CREATE TABLE buses (
            bus_id INTEGER PRIMARY KEY AUTOINCREMENT,
            bus_name TEXT NOT NULL,
            bus_number TEXT UNIQUE NOT NULL,
            source TEXT NOT NULL,
            destination TEXT NOT NULL,
            departure_time TIME NOT NULL,
            arrival_time TIME NOT NULL,
            total_seats INTEGER NOT NULL,
            available_seats INTEGER NOT NULL,
            fare REAL NOT NULL,
            bus_type TEXT,
            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        )
    ''')
    print("✓ Buses table created")
    
    # Create Reservations table
    cursor.execute('''
        CREATE TABLE reservations (
            reservation_id INTEGER PRIMARY KEY AUTOINCREMENT,
            user_id INTEGER NOT NULL,
            bus_id INTEGER NOT NULL,
            reservation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
            number_of_seats INTEGER NOT NULL,
            total_fare REAL NOT NULL,
            seat_numbers TEXT,
            status TEXT DEFAULT 'CONFIRMED',
            FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
            FOREIGN KEY (bus_id) REFERENCES buses(bus_id) ON DELETE CASCADE
        )
    ''')
    print("✓ Reservations table created")
    
    # Create indexes
    cursor.execute('CREATE INDEX idx_user_email ON users(email)')
    cursor.execute('CREATE INDEX idx_bus_route ON buses(source, destination)')
    cursor.execute('CREATE INDEX idx_reservation_user ON reservations(user_id)')
    cursor.execute('CREATE INDEX idx_reservation_bus ON reservations(bus_id)')
    print("✓ Indexes created")
    
    # Insert sample users
    print("\nInserting sample data...")
    users = [
        ('John Doe', 'john@example.com', '555-0001', 'test1', 'password123'),
        ('Jane Smith', 'jane@example.com', '555-0002', 'test2', 'password123'),
        ('Bob Johnson', 'bob@example.com', '555-0003', 'test3', 'password123'),
    ]
    
    cursor.executemany('''
        INSERT INTO users (full_name, email, phone, username, password)
        VALUES (?, ?, ?, ?, ?)
    ''', users)
    print(f"✓ Inserted {len(users)} sample users")
    
    # Insert sample buses
    buses = [
        ('Express Bus Ltd', 'EXP-001', 'New York', 'Boston', '08:00:00', '12:00:00', 50, 50, 45.50, 'AC'),
        ('City Coach', 'CC-002', 'New York', 'Philadelphia', '09:30:00', '13:30:00', 45, 45, 35.75, 'Non-AC'),
        ('Premium Travel', 'PT-003', 'Boston', 'Washington DC', '07:00:00', '14:00:00', 40, 40, 65.00, 'AC Sleep'),
        ('Quick Routes', 'QR-004', 'Philadelphia', 'New York', '10:00:00', '13:00:00', 50, 50, 38.50, 'AC'),
        ('Comfort Journey', 'CJ-005', 'Boston', 'New York', '11:00:00', '15:00:00', 42, 42, 42.25, 'AC'),
        ('Luxury Express', 'LE-006', 'New York', 'Boston', '14:00:00', '18:00:00', 35, 35, 55.00, 'AC Premium'),
        ('Budget Traveler', 'BT-007', 'Philadelphia', 'Boston', '06:00:00', '12:00:00', 60, 60, 32.00, 'Non-AC'),
    ]
    
    cursor.executemany('''
        INSERT INTO buses (bus_name, bus_number, source, destination, departure_time, arrival_time, total_seats, available_seats, fare, bus_type)
        VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
    ''', buses)
    print(f"✓ Inserted {len(buses)} sample buses")
    
    # Commit and close
    conn.commit()
    conn.close()
    
    print(f"\n✅ Database setup complete!")
    print(f"📁 Database file: {DB_PATH}")
    print(f"📊 Location: {os.path.abspath(DB_PATH)}")
    print("\nYou can now start the Bus Reservation System!")

if __name__ == "__main__":
    create_database()
