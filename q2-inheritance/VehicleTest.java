// Agyekum Leslie  Student ID: 22459827  Question 2

public class VehicleTest {
    public static void main(String[] args) {
        System.out.println("=== Question 2: Transport Fares Inheritance Test (20 km Trip) ===");

        Vehicle[] fleet = {
                new Trotro("GR-1234-24", 15, 3.00, "Madina - Circle"),
                new Taxi("GW-4567-23", 10.00, true),
                new IntercityBus("GT-8890-22", 45, 25.00, "STC"),
                new VipBus("GE-2025-25", 32, 40.00, "VIP Jeoun", true)
        };

        double tripDistance = 20.0;
        for (Vehicle v : fleet) {
            System.out.printf("%s | 20 km Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(tripDistance));
        }
    }
}
