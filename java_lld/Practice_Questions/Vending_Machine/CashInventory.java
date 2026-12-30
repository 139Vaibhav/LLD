package java_lld.Practice_Questions.Vending_Machine;
import java.util.*;

public class CashInventory {
    private final Map<Denomination, Integer> cashInventory;

    public CashInventory() {
        cashInventory = new HashMap<>();
    }

    public void addCash(Denomination denomination, int quantity) {
        cashInventory.put(denomination, cashInventory.getOrDefault(denomination, 0) + quantity);
    }

    public Map<Denomination, Integer> getCashInventory() {
        return cashInventory;
    }

    public void removeCash(Denomination denomination, int quantity) {
        int availableQuantity = cashInventory.getOrDefault(denomination, 0);
        if (availableQuantity < quantity) {
            throw new IllegalArgumentException("Insufficient cash of denomination: " + denomination);
        }
        cashInventory.put(denomination, cashInventory.getOrDefault(denomination, 0) - quantity);
    }
}
