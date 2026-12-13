public class UPIPayment extends Payment{

    @Override
    public void processPayment() {
//        super.processPayment();
        System.out.println("UPI payment processed.");
    }


    @Override
    public void generateReceipt() {
//        super.generateReceipt();
        System.out.println("UPI receipt generated..");
    }
}
