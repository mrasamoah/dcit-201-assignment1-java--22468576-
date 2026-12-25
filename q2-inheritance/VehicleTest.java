
public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {

            new Trotro("GR-1234-24", 15, 5.0, "Legon to Madina"),

            new Taxi("GW-4567-25", 10.0, true),

            new IntercityBus("GT-7890-24", 50, 30.0, "STC"),

            new VipBus("GV-1234-25", 30, 50.0, "VIP Jeoun", true)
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
