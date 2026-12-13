public class PayPalPayment extends Payment{

    @Override
    public void processPayment() {
//        super.processPayment();
        System.out.println("PayPal payment processed.");
    }

    @Override
    public void generateReceipt() {
//        super.generateReceipt();
        System.out.println("PayPal receipt generated..");
    }
}
