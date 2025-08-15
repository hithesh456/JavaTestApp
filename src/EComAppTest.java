public class EComAppTest {
    public static void main(String[] args) {
        BankTransaction Bt = null;
        String bankType = "Sbi";
        if (bankType == "Sbi"){
            Bt = new SbiImpl();
        }
        else if (bankType == "Hdfc"){
            Bt = new HdfcImpl();
        }
        Bt.doTransaction(123,456,1000);
        Bt.getTransactionDetails(934);
        Bt.print();
    }
}
