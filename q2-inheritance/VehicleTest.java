
// Name: Asare Herbert Henry
// Student ID: 22451786
// Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Vehicle("GE-1111-21", 5, 8.0),
                new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle"),
                new Taxi("GW-5678-23", 10.0, true),
                new IntercityBus("AS-2468-22", 45, 20.0, "STC"),
                new VipBus("GT-1357-25", 30, 30.0, "VIP", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}