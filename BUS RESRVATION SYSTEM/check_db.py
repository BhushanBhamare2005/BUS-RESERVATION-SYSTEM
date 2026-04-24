import sqlite3

conn = sqlite3.connect('bus_reservation.db')
cursor = conn.cursor()

# Check tables
cursor.execute("SELECT name FROM sqlite_master WHERE type='table'")
tables = cursor.fetchall()
print('Tables in database:')
for table in tables:
    print(f'  ✓ {table[0]}')

# Check users
cursor.execute('SELECT COUNT(*) FROM users')
user_count = cursor.fetchone()[0]
print(f'\nSample Users: {user_count}')

cursor.execute('SELECT username, full_name FROM users LIMIT 3')
for row in cursor.fetchall():
    print(f'  - {row[0]}: {row[1]}')

# Check buses
cursor.execute('SELECT COUNT(*) FROM buses')
bus_count = cursor.fetchone()[0]
print(f'\nSample Buses: {bus_count}')

conn.close()
print('\nDatabase check complete!')
