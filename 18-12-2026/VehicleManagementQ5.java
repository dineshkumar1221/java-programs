
class VehicleQ5 {

    protected void startEngine() {
        System.out.println("Vehicle engine started");
    }

    protected double calculateMileage() {
        return 0;
    }

    public void displayVehicleDetails() {
        System.out.println("Vehicle Details");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle servicing");
    }
}

class PetrolCarQ5 extends VehicleQ5 {

    @Override
    public void startEngine() {
        System.out.println("Petrol engine started");
    }

    @Override
    public double calculateMileage() {
        return 20.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Petrol Car");
    }
}

class ElectricCarQ5 extends VehicleQ5 {

    @Override
    public void startEngine() {
        System.out.println("Electric motor started");
    }

    @Override
    public double calculateMileage() {
        return 8.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Electric Car");
    }
}

class HybridCarQ5 extends VehicleQ5 {

    @Override
    public void startEngine() {
        System.out.println("Hybrid engine started");
    }

    @Override
    public double calculateMileage() {
        return 25.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Hybrid Car");
    }
}

public class VehicleManagementQ5 {

    public static void main(String[] args) {

        VehicleQ5 v;

        v = new PetrolCarQ5();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();

        v = new ElectricCarQ5();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();

        v = new HybridCarQ5();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();

        v.serviceVehicle();
    }
}
