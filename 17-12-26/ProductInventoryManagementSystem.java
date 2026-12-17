class ProductInventoryManagementSystem {
    int productId;
    String productName;
    double price;

    static double taxPercentage;

    static {
        taxPercentage = 18.0;
        System.out.println("Inventory Management System Loaded");
    }

    ProductInventoryManagementSystem(int id, String name, double p) {
        productId = id;
        productName = name;
        price = p;
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: Rs." + price);
        System.out.println("Final Price: Rs." +
            calculateFinalPrice(price));
    }

    static void updateTax(double tax) {
        taxPercentage = tax;
    }

    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }

    public static void main(String[] args) {
        ProductInventoryManagementSystem p1 =
            new ProductInventoryManagementSystem(101, "Laptop", 50000);
        ProductInventoryManagementSystem p2 =
            new ProductInventoryManagementSystem(102, "Mobile", 20000);
        ProductInventoryManagementSystem p3 =
            new ProductInventoryManagementSystem(103, "Headphones", 2000);

        System.out.println("Initial Tax: " + taxPercentage + "%");
        p1.display();
        p2.display();
        p3.display();

        updateTax(12.0);

        System.out.println("\nUpdated Tax: " + taxPercentage + "%");
        p1.display();
        p2.display();
        p3.display();
    }
}