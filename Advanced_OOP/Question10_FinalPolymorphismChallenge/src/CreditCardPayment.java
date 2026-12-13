public class CreditCardPayment extends Payment{

    @Override
    public void processPayment() {
//        super.processPayment();
        System.out.println("Credit Card payment processed.");
    }

    @Override
    public void generateReceipt() {
//        super.generateReceipt();
        System.out.println("Credit Card receipt generated..");
    }
}
