
class Vehicle {
    int regNo;
    String brand;
    double rent;

    Vehicle() {
        System.out.println("Vehicle Default Constructor");
    }

    Vehicle(int r, String b, double rent) {
        this.regNo = r;
        this.brand = b;
        this.rent = rent;
        System.out.println("Vehicle Parameterized Constructor");
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car() {
        super();
        System.out.println("Car Default Constructor");
    }

    Car(int r, String b, double rent, int seats, boolean ac) {
        super(r, b, rent);
        this.seats = seats;
        this.ac = ac;
        System.out.println("Car Parameterized Constructor");
    }

    // Copy constructor
    Car(Car c) {
        super(c.regNo, c.brand, c.rent);
        this.seats = c.seats;
        this.ac = c.ac;
        System.out.println("Car Copy Constructor");
    }

    double calculateRent(int days) {
        double total = rent * days;

        if (ac) {
            total = total + (total * 10 / 100);
        }

        return total;
    }

    void display(int days) {
        System.out.println("Registration Number: " + regNo);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rent);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
        System.out.println("Total Rent: " + calculateRent(days));
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        System.out.println("Full Details:");
        Car c1 = new Car(101, "BMW", 2000, 5, true);
        c1.display(3);

        System.out.println("\nPlaceholder Entry:");
        Car c2 = new Car();

        System.out.println("\nClone Entry:");
        Car c3 = new Car(c1);
        c3.display(2);
    }
}
