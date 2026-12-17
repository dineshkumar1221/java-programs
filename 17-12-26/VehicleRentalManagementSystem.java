class VehicleRentalManagementSystem {
    String registrationNumber;
    String vehicleType;

    static int totalVehicles = 0;

    VehicleRentalManagementSystem(String number, String type) {
        registrationNumber = number;
        vehicleType = type;
        totalVehicles++;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
    }

    static void displayTotalVehicles() {
        System.out.println("Total Vehicles: " + totalVehicles);
    }

    static boolean compareCategory(
        VehicleRentalManagementSystem v1,
        VehicleRentalManagementSystem v2) {

        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }

    public static void main(String[] args) {
        VehicleRentalManagementSystem v1 =
            new VehicleRentalManagementSystem("TN01AB1234", "Car");
        VehicleRentalManagementSystem v2 =
            new VehicleRentalManagementSystem("TN02CD5678", "Bike");
        VehicleRentalManagementSystem v3 =
            new VehicleRentalManagementSystem("TN03EF9012", "Car");

        v1.display();
        v2.display();
        v3.display();

        displayTotalVehicles();

        if (compareCategory(v1, v3)) {
            System.out.println("Both vehicles belong to the same category");
        } else {
            System.out.println("Vehicles belong to different categories");
        }
    }
}