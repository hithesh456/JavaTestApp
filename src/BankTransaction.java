// High-level interface for all bank transactions
public interface BankTransaction extends IPrinter{
    int minAMount = 100;
    boolean doTransaction(int fromAcc, int toAcc, int amount);

    void rollback(int tranId);

    String getTransactionDetails(int tranId);

}

