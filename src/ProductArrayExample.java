public class ProductArrayExample {

    // Function that returns an array of products
    public static Product[] getProducts() {
        Product[] products = new Product[4];  // Fixed size array
        products[0] = new Product(1, "Laptop", 799.99);
        products[1] = new Product(2, "Smartphone", 599.49);
        products[2] = new Product(3, "Headphones", 99.99);
        products[3] = new Product(4);
        return products;
    }
    public static void main(String[] args) {
        Product[] productList = getProducts();
        System.out.println("Available Products:");
        for (Product p : productList) {
            p.display();
        }
    }
}