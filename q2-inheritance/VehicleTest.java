//Nana Kwame Oware Gyekye 22492333 question 2


public class VehicleTest {
public static void main(String[] args) {
    Vehicle[] vehicles = {
    new Trotro("GR-1234-24", 15, 2.00, "Accra-Kasoa"),
    new Taxi("GR-5678-24", 5.00, true),
    new IntercityBus("AS-1111-24", 40, 10.00, "STC"),
    new VipBus("VIP-2222-24", 30, 20.00, "VIP", true)
};

for (Vehicle vehicle : vehicles) {
    System.out.println(vehicle.getDetails());
    System.out.printf("Fare for 20 km: GHS %.2f%n", vehicle.calculateFare(20));
}

}

}
