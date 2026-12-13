public class Main {

    public static void main(String[] args) {

        Payment payment;

        payment = new CreditCardPayment();
        payment.processPayment();
        payment.generateReceipt();

        System.out.println();

        payment = new UPIPayment();
        payment.processPayment();
        payment.generateReceipt();

        System.out.println();

        payment = new CashPayment();
        payment.processPayment();
        payment.generateReceipt();

        System.out.println();

        payment = new PayPalPayment();
        payment.processPayment();
        payment.generateReceipt();
    }
}
