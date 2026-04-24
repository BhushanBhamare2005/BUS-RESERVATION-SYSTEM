import sqlite3

conn = sqlite3.connect('bus_reservation.db')
cursor = conn.cursor()

# Clear existing buses and reservations
cursor.execute('DELETE FROM reservations')
cursor.execute('DELETE FROM buses')

print("Adding Maharashtra Bus Routes...")

# Comprehensive Maharashtra bus data
buses = [
    # Mumbai Routes
    ('Express Bus Ltd', 'EXP-001', 'Mumbai', 'Pune', '06:00:00', '10:00:00', 50, 50, 350.00, 'AC'),
    ('City Coach', 'CC-002', 'Mumbai', 'Nagpur', '08:00:00', '16:00:00', 45, 45, 550.00, 'AC'),
    ('Premium Travel', 'PT-003', 'Mumbai', 'Aurangabad', '07:00:00', '13:00:00', 40, 40, 450.00, 'AC Sleep'),
    ('Quick Routes', 'QR-004', 'Mumbai', 'Nashik', '09:00:00', '12:00:00', 50, 50, 250.00, 'AC'),
    ('Comfort Journey', 'CJ-005', 'Mumbai', 'Ahmednagar', '10:00:00', '13:00:00', 42, 42, 300.00, 'AC'),
    
    # Pune Routes
    ('Safe Travel', 'ST-006', 'Pune', 'Mumbai', '06:30:00', '10:30:00', 48, 48, 350.00, 'AC'),
    ('Luxury Express', 'LE-007', 'Pune', 'Nagpur', '08:00:00', '15:00:00', 35, 35, 450.00, 'AC Premium'),
    ('Budget Traveler', 'BT-008', 'Pune', 'Aurangabad', '07:00:00', '12:00:00', 60, 60, 300.00, 'Non-AC'),
    ('Shatabdi Express', 'SE-009', 'Pune', 'Nashik', '10:00:00', '13:00:00', 45, 45, 200.00, 'AC'),
    ('Royal Travels', 'RT-010', 'Pune', 'Sangli', '09:00:00', '12:00:00', 40, 40, 250.00, 'AC'),
    
    # Nagpur Routes
    ('Metro Bus', 'MB-011', 'Nagpur', 'Mumbai', '09:00:00', '17:00:00', 50, 50, 550.00, 'AC'),
    ('City Express', 'CE-012', 'Nagpur', 'Pune', '08:00:00', '15:00:00', 45, 45, 450.00, 'AC'),
    ('Orange City', 'OC-013', 'Nagpur', 'Aurangabad', '07:00:00', '12:00:00', 50, 50, 350.00, 'AC'),
    ('Pride Travels', 'PR-014', 'Nagpur', 'Amravati', '10:00:00', '13:00:00', 40, 40, 200.00, 'Non-AC'),
    ('Samrat Travels', 'SR-015', 'Nagpur', 'Wardha', '09:00:00', '12:00:00', 42, 42, 180.00, 'AC'),
    
    # Aurangabad Routes
    ('Ajanta Express', 'AJ-016', 'Aurangabad', 'Mumbai', '08:00:00', '14:00:00', 50, 50, 450.00, 'AC'),
    ('Ellora Tours', 'EL-017', 'Aurangabad', 'Pune', '09:00:00', '14:00:00', 45, 45, 300.00, 'AC'),
    ('Historic Travels', 'HT-018', 'Aurangabad', 'Nashik', '07:00:00', '11:00:00', 40, 40, 250.00, 'AC'),
    ('Marathon Travels', 'MR-019', 'Aurangabad', 'Parbhani', '10:00:00', '13:00:00', 38, 38, 150.00, 'Non-AC'),
    ('Wonder Travels', 'WD-020', 'Aurangabad', 'Jalna', '08:00:00', '11:00:00', 42, 42, 120.00, 'AC'),
    
    # Nashik Routes
    ('Wine City Express', 'WC-021', 'Nashik', 'Mumbai', '07:00:00', '10:00:00', 50, 50, 250.00, 'AC'),
    ('Sula Travels', 'SU-022', 'Nashik', 'Pune', '08:00:00', '11:00:00', 45, 45, 200.00, 'AC'),
    ('Godavari Tours', 'GT-023', 'Nashik', 'Aurangabad', '09:00:00', '13:00:00', 48, 48, 250.00, 'AC'),
    ('Trambak Tours', 'TR-024', 'Nashik', 'Ahmednagar', '10:00:00', '13:00:00', 40, 40, 150.00, 'Non-AC'),
    ('Nashikkar Express', 'NE-025', 'Nashik', 'Malegaon', '11:00:00', '14:00:00', 42, 42, 100.00, 'AC'),
    
    # Ahmednagar Routes
    ('Ahmed Express', 'AH-026', 'Ahmednagar', 'Mumbai', '09:00:00', '13:00:00', 50, 50, 300.00, 'AC'),
    ('Sina Traveler', 'SI-027', 'Ahmednagar', 'Pune', '10:00:00', '13:00:00', 45, 45, 250.00, 'AC'),
    ('Godavari Express', 'GE-028', 'Ahmednagar', 'Nashik', '08:00:00', '11:00:00', 40, 40, 150.00, 'Non-AC'),
    ('Paithan Tours', 'PT-029', 'Ahmednagar', 'Aurangabad', '09:00:00', '13:00:00', 42, 42, 200.00, 'AC'),
    ('Shrirampur Coach', 'SC-030', 'Ahmednagar', 'Karjat', '10:00:00', '12:00:00', 38, 38, 120.00, 'Non-AC'),
    
    # Amravati Routes
    ('Amrit Travels', 'AM-031', 'Amravati', 'Nagpur', '09:00:00', '12:00:00', 50, 50, 200.00, 'AC'),
    ('Vidarbha Express', 'VB-032', 'Amravati', 'Wardha', '10:00:00', '13:00:00', 45, 45, 150.00, 'Non-AC'),
    ('Raja Express', 'RJ-033', 'Amravati', 'Akola', '08:00:00', '11:00:00', 48, 48, 180.00, 'AC'),
    ('Aster Travels', 'AS-034', 'Amravati', 'Yavatmal', '11:00:00', '15:00:00', 40, 40, 220.00, 'AC'),
    
    # Sangli Routes
    ('Sangli Traveler', 'SG-035', 'Sangli', 'Pune', '09:00:00', '12:00:00', 50, 50, 250.00, 'AC'),
    ('Grape City', 'GC-036', 'Sangli', 'Kolhapur', '10:00:00', '13:00:00', 45, 45, 150.00, 'Non-AC'),
    ('Krishna Tours', 'KR-037', 'Sangli', 'Belgaum', '08:00:00', '12:00:00', 42, 42, 300.00, 'AC'),
    
    # Kolhapur Routes
    ('Kolhapur Express', 'KG-038', 'Kolhapur', 'Sangli', '09:00:00', '12:00:00', 50, 50, 150.00, 'AC'),
    ('Mahalakshmi Travels', 'ML-039', 'Kolhapur', 'Belgaum', '08:00:00', '12:00:00', 45, 45, 250.00, 'AC'),
    ('Shirol Tours', 'SH-040', 'Kolhapur', 'Karad', '10:00:00', '12:00:00', 40, 40, 100.00, 'Non-AC'),
    
    # Solapur Routes
    ('Solapur Express', 'SL-041', 'Solapur', 'Pune', '08:00:00', '12:00:00', 48, 48, 300.00, 'AC'),
    ('Ujani Tours', 'UJ-042', 'Solapur', 'Belgaum', '09:00:00', '13:00:00', 45, 45, 350.00, 'AC'),
    
    # Wardha Routes
    ('Wardha Traveler', 'WR-043', 'Wardha', 'Nagpur', '10:00:00', '13:00:00', 50, 50, 180.00, 'AC'),
    ('Seoni Coach', 'SE-044', 'Wardha', 'Amravati', '09:00:00', '12:00:00', 40, 40, 150.00, 'Non-AC'),
    
    # Akola Routes
    ('Akola Express', 'AK-045', 'Akola', 'Amravati', '10:00:00', '13:00:00', 48, 48, 180.00, 'AC'),
    ('Buldana Tours', 'BD-046', 'Akola', 'Yavatmal', '09:00:00', '13:00:00', 45, 45, 200.00, 'Non-AC'),
    
    # Yavatmal Routes
    ('Yavatmal Express', 'YA-047', 'Yavatmal', 'Amravati', '10:00:00', '14:00:00', 50, 50, 220.00, 'AC'),
    ('Digras Tours', 'DG-048', 'Yavatmal', 'Akola', '09:00:00', '13:00:00', 42, 42, 200.00, 'Non-AC'),
    
    # Dhule Routes
    ('Dhule Express', 'DH-049', 'Dhule', 'Nashik', '06:00:00', '09:00:00', 50, 50, 180.00, 'AC'),
    ('Tapti Tours', 'TT-050', 'Nashik', 'Dhule', '10:00:00', '13:00:00', 48, 48, 180.00, 'AC'),
    ('Diamond City', 'DC-051', 'Dhule', 'Aurangabad', '07:00:00', '12:00:00', 45, 45, 300.00, 'AC'),
    ('Historic Route', 'HR-052', 'Aurangabad', 'Dhule', '08:00:00', '13:00:00', 42, 42, 300.00, 'Non-AC'),
    ('Dhule-Mumbai Direct', 'DM-053', 'Dhule', 'Mumbai', '05:00:00', '11:00:00', 50, 50, 400.00, 'AC'),
    ('Mumbai-Dhule Direct', 'MD-054', 'Mumbai', 'Dhule', '09:00:00', '15:00:00', 48, 48, 400.00, 'AC'),
    
    # Nandurbar Routes
    ('Nandurbar Express', 'ND-055', 'Nandurbar', 'Dhule', '06:30:00', '08:00:00', 50, 50, 120.00, 'AC'),
    ('Satpura Tours', 'SP-056', 'Dhule', 'Nandurbar', '10:30:00', '12:00:00', 48, 48, 120.00, 'Non-AC'),
    ('Nandurbar-Nashik Route', 'NN-057', 'Nandurbar', 'Nashik', '07:00:00', '11:00:00', 45, 45, 250.00, 'AC'),
    ('Nashik-Nandurbar Route', 'NR-058', 'Nashik', 'Nandurbar', '11:00:00', '15:00:00', 42, 42, 250.00, 'Non-AC'),
    ('Nandurbar-Mumbai Express', 'NM-059', 'Nandurbar', 'Mumbai', '04:00:00', '11:00:00', 50, 50, 450.00, 'AC Sleep'),
    ('Mumbai-Nandurbar Express', 'MN-060', 'Mumbai', 'Nandurbar', '10:00:00', '17:00:00', 48, 48, 450.00, 'AC'),
    
    # Dondaicha Routes
    ('Dondaicha Express', 'DD-061', 'Dondaicha', 'Pune', '06:00:00', '12:00:00', 50, 50, 320.00, 'AC'),
    ('Pune Direct', 'PD-062', 'Pune', 'Dondaicha', '07:00:00', '13:00:00', 48, 48, 320.00, 'AC'),
    ('Jalgaon Traveler', 'JT-063', 'Dondaicha', 'Nashik', '08:00:00', '11:00:00', 45, 45, 200.00, 'AC'),
    ('Nashik Link', 'NL-064', 'Nashik', 'Dondaicha', '10:00:00', '13:00:00', 42, 42, 200.00, 'Non-AC'),
    ('Dondaicha-Mumbai Route', 'DU-065', 'Dondaicha', 'Mumbai', '05:30:00', '13:00:00', 50, 50, 380.00, 'AC'),
    ('Mumbai-Dondaicha Route', 'MD-066', 'Mumbai', 'Dondaicha', '08:00:00', '16:00:00', 48, 48, 380.00, 'AC'),
]

cursor.executemany('''
    INSERT INTO buses (bus_name, bus_number, source, destination, departure_time, arrival_time, total_seats, available_seats, fare, bus_type)
    VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
''', buses)

print(f"✓ Added {len(buses)} buses with Maharashtra routes (including Dhule, Nandurbar & Dondaicha)")

# Get all unique locations
cursor.execute('SELECT DISTINCT source FROM buses ORDER BY source')
sources = [row[0] for row in cursor.fetchall()]

print(f"\n📍 Available Locations ({len(sources)}):")
for src in sources:
    print(f"  ✓ {src}")

# Get bus count
cursor.execute('SELECT COUNT(*) FROM buses')
total_buses = cursor.fetchone()[0]
print(f"\n🚌 Total Buses: {total_buses}")

conn.commit()
conn.close()

print("\n✅ Database updated successfully!")
