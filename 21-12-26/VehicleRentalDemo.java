
abstract class Vehicle {

    final String registrationNumber;
    double rentalRate;

    
    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    
    void calculateRentalAmount(int days) {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Amount: Rs. " + (rentalRate * days));
    }

 
    abstract double calculateCharge(int days);
}

class Car extends Vehicle {

    Car(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    @Override
    double calculateCharge(int days) {
        return (rentalRate * days) + 500;
    }
}

class Bike extends Vehicle {

    Bike(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    @Override
    double calculateCharge(int days) {
        return (rentalRate * days) + 100;
    }
}


class VehicleRentalDemo {

    public static void main(String[] args) {

        Car car = new Car("TN45AB1234", 1000);
n
        Bike bike = new Bike("TN45CD5678", 500);

        System.out.println("CAR DETAILS");
        System.out.println("Registration Number: " + car.registrationNumber);
        System.out.println("Rental Amount: Rs. " + car.calculateCharge(2));

        System.out.println();

        System.out.println("BIKE DETAILS");
        System.out.println("Registration Number: " + bike.registrationNumber);
        System.out.println("Rental Amount: Rs. " + bike.calculateCharge(2));
    }
}
