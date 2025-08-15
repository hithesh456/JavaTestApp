public class HdfcImpl implements BankTransaction, IPrinter {

    @Override
    public boolean doTransaction(int fromAcc, int toAcc, int amount) {
        System.out.println("Inside Hdfc do transaction method");
        return false;
    }
    @Override
    public void rollback(int tranId) {
        System.out.println("Inside Hdfc do rollback method");
    }
    @Override
    public String getTransactionDetails(int tranId) {
        System.out.println("Inside Hdfc do getTransactionDetails method");
        return "";
    }

    @Override
    public void print() {
        System.out.println("HDFC print");
    }
}
