package java_lld.Practice_Questions.Vending_Machine;
import java.util.*;

public interface DispenseService {
    boolean dispence(String transactionId, int productId); 
    // Update transaction status
    void dispenceChange(Map<Denomination, Integer> change);
}
