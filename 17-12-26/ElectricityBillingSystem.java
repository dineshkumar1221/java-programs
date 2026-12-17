class ElectricityBillingSystem {
    int consumerNumber;
    double unitsConsumed;

    static double pricePerUnit = 5.50;

    ElectricityBillingSystem(int number, double units) {
        consumerNumber = number;
        unitsConsumed = units;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Bill Amount: Rs." +
            calculateBill(unitsConsumed));
    }

    static void updateRate(double rate) {
        pricePerUnit = rate;
    }

    static double calculateBill(double units) {
        return units * pricePerUnit;
    }

    public static void main(String[] args) {
        ElectricityBillingSystem c1 =
            new ElectricityBillingSystem(101, 100);
        ElectricityBillingSystem c2 =
            new ElectricityBillingSystem(102, 200);

        System.out.println("Initial Rate: Rs." + pricePerUnit);
        c1.display();
        c2.display();

        updateRate(7.00);

        System.out.println("\nUpdated Rate: Rs." + pricePerUnit);
        c1.display();
        c2.display();
    }
}