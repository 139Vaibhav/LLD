package java_lld.Practice_Questions.Vending_Machine;

public class Product {
    private int productId;
    private String name;
    private static int price;

    public Product(String name, int price) {
        this.productId = (int) (Math.random() * 10000); // Generate a random product ID
        this.name = name;
        this.price = price;
    }
    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public static int getPrice(int productId) {
        return this.price;
    }
}
