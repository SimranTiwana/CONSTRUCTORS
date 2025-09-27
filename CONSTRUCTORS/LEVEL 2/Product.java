class Product {
    String productName;
    double price;
    static int totalProducts;

    Product(String n, double p) {
        productName = n;
        price = p;
        totalProducts++;
    }

    void displayProductDetails() {
        System.out.println("Product: " + productName + ", Price: " + price);
    }

    static void displayTotalProducts() {
        System.out.println("Total Products: " + totalProducts);
    }

    public static void main(String[] args) {
        Product p1 = new Product("Pen", 550);
        Product p2 = new Product("Diary", 2000);

        p1.displayProductDetails();
        p2.displayProductDetails();

        Product.displayTotalProducts();
    }
}
