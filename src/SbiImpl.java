public class SbiImpl implements BankTransaction, IPrinter {

    @Override
    public boolean doTransaction(int fromAcc, int toAcc, int amount) {
        System.out.println("Inside Sbi do transaction method");
        return false;
    }
    @Override
    public void rollback(int tranId) {
        System.out.println("Inside Sbi do rollback method");

    }
    @Override
    public String getTransactionDetails(int tranId) {
        System.out.println("Inside Sbi do getTransactionDetails method");
        return "";
    }

    @Override
    public void print() {
        System.out.println("SBI print");
    }
    public void f1() {
        System.out.println("inside F1 method");
    }
}
