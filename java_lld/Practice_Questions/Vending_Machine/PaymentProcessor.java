package java_lld.Practice_Questions.Vending_Machine;

public class PaymentProcessor {
    private int amountReceivied;
    private int productId;


    public PaymentProcessor(int amountReceivied, int productId){
        this.amountReceivied = amountReceivied;
        this.productId = productId;
    }

    public boolean validate(int amountReceivied, int productId){
        int quantity = ProductInventory.getQuantity(productId);
        if(quantity<=0) return false;
        
        int price = Product.getPrice(productId);
        if(amountReceivied < price){
            // Update the transaction status
            // throw error
            return false;
        }
        else{
            boolean isPossible = ChangeCalculator.verify(amountReceivied, price);
            if(isPossible){
                return true;
                // After this the dispenseService will be called
            }
            else{
                return false;
            }
        }
    }

}
