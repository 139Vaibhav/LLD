package java_lld.Practice_Questions.Vending_Machine;

public class Transaction {
    private int transactionId;
    private TransactionStatus status;
    private int amountReceivied;
    private int productId;
    private boolean 


    public Transaction() {
        System.out.println("New Transaction Started");
        // this.transactionId = (int) Math.random()*10000;
        // this.status = TransactionStatus.CREATED;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void updateStatus() {
        // basically move to the next success full transaction status
        if(status==TransactionStatus.CREATED)
            status=TransactionStatus.IN_PROGRESS;
        if(status==TransactionStatus.IN_PROGRESS)
            status=TransactionStatus.COMPLETED;

    }

    boolean validate = PaymentProcessor.validate(amountReceivied, productId);
    if(validate){
        List<Integer> change = ChangeCalculator.getChange(amountReceivied, productId);
        DispenseService.dispenceChange(change);
    }
}
