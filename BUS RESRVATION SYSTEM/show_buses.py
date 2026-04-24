import sqlite3

conn = sqlite3.connect('bus_reservation.db')
cursor = conn.cursor()

cursor.execute('SELECT bus_number, bus_name, source, destination, departure_time, arrival_time, fare, bus_type FROM buses ORDER BY source, destination')
buses = cursor.fetchall()

print('=' * 130)
print(f"{'Bus ID':<12} {'Bus Name':<20} {'Source':<15} {'Destination':<15} {'Departure':<12} {'Arrival':<12} {'Fare':<10} {'Type':<15}")
print('=' * 130)

for bus in buses:
    print(f"{bus[0]:<12} {bus[1]:<20} {bus[2]:<15} {bus[3]:<15} {bus[4]:<12} {bus[5]:<12} ₹{bus[6]:<9.0f} {bus[7]:<15}")

print('=' * 130)
print(f'Total Buses: {len(buses)}')
conn.close()
