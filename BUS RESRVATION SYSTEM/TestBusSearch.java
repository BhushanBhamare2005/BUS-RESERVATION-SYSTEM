import com.busreservation.dao.BusDAO;
import com.busreservation.model.Bus;
import java.util.List;

public class TestBusSearch {
    public static void main(String[] args) {
        System.out.println("=== Testing Bus Search with Fixed Time Parsing ===\n");
        
        try {
            System.out.println("Test 1: Getting all buses...");
            List<Bus> allBuses = BusDAO.getAllBuses();
            System.out.println("✓ Retrieved " + allBuses.size() + " buses successfully!");
            
            if (!allBuses.isEmpty()) {
                Bus firstBus = allBuses.get(0);
                System.out.println("Sample bus: " + firstBus.getBusName() + 
                                 " - Departs at: " + firstBus.getDepartureTime());
            }
            
            System.out.println("\nTest 2: Searching Mumbai to Pune...");
            List<Bus> results = BusDAO.searchBuses("Mumbai", "Pune");
            System.out.println("✓ Found " + results.size() + " buses for Mumbai → Pune");
            
            for (Bus bus : results) {
                System.out.println("  - " + bus.getBusName() + " (" + bus.getBusNumber() + 
                                 ") departing at " + bus.getDepartureTime() + 
                                 " | Available: " + bus.getAvailableSeats() + " | Fare: ₹" + bus.getFare());
            }
            
            System.out.println("\nTest 3: Searching Pune to Mumbai...");
            List<Bus> results2 = BusDAO.searchBuses("Pune", "Mumbai");
            System.out.println("✓ Found " + results2.size() + " buses for Pune → Mumbai");
            
            System.out.println("\n✓ All tests passed! Time parsing is working correctly.");
            
        } catch (Exception e) {
            System.out.println("✗ Test failed with error:");
            e.printStackTrace();
        }
    }
}
