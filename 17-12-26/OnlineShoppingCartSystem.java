class OnlineShoppingCartSystem {
    String customerName;
    int cartProducts;

    static int totalProducts = 0;

    OnlineShoppingCartSystem(String name) {
        customerName = name;
        cartProducts = 0;
    }

    void addProduct(int quantity) {
        cartProducts += quantity;
        totalProducts += quantity;
    }

    void displayCart() {
        System.out.println("Customer: " + customerName);
        System.out.println("Products in Cart: " + cartProducts);
    }

    static void displayTotalProducts() {
        System.out.println("Total Products: " + totalProducts);
    }

    public static void main(String[] args) {
        OnlineShoppingCartSystem c1 =
            new OnlineShoppingCartSystem("Arun");
        OnlineShoppingCartSystem c2 =
            new OnlineShoppingCartSystem("Bala");
        OnlineShoppingCartSystem c3 =
            new OnlineShoppingCartSystem("Divya");

        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();

        displayTotalProducts();
    }
}