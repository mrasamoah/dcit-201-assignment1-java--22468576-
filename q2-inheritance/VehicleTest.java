//Asamoah Kingley Ofosu 22468576 Question 2
public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {

            new Trotro("GR-1894-24", 18, 9.0, "Kasoa to Madina"),

            new Taxi("GW-4567-12", 20.0, true),

            new IntercityBus("GT-9054-24", 55, 40.0, "STC"),

            new VipBus("AS-2374-25", 60, 50.0, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf(
                "Fare for 20 km: GHS %.2f%n",
                vehicle.calculateFare(20)
            );

            System.out.println();
        }
    }
}
