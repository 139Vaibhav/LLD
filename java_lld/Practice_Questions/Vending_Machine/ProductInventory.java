package java_lld.Practice_Questions.Vending_Machine;
import java.util.*;

public class ProductInventory {
    private static Map<Integer, Integer> productInventory;

    public ProductInventory(Product productId, int quantity) {
        productInventory = new HashMap<>();
    }

    public static int getQuantity(int productId) {
        return productInventory.get(productId);
    }

    public void addQuantity(int productId, int quantity) {
        productInventory.put(productId, productInventory.getOrDefault(productId, 0)+quantity);
    }
}
