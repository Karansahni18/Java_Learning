public class CashPayment extends Payment{

    @Override
    public void processPayment() {
//        super.processPayment();
        System.out.println("Cash payment processed.");
    }

    @Override
    public void generateReceipt() {
//        super.generateReceipt();
        System.out.println("Cash receipt generated..");
    }
}
