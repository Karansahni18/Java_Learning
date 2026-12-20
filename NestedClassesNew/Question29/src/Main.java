interface PaymentMethod {
    void pay(double amount);
}

public class Main {

    public static void main(String[] args) {

        Payment payment = new Payment("Karan", "UPI");

        payment.processPayment();
    }
}

class Payment {

    private final String customerName;
    private final String paymentMode;

    public Payment(String customerName, String paymentMode) {
        this.customerName = customerName;
        this.paymentMode = paymentMode;
    }

    void processPayment() {

        double amount = 2500.50;

        PaymentMethod paymentMethod = new PaymentMethod() {


            @Override
            public void pay(double amount) {
                System.out.println("Customer: " + customerName);
                System.out.println("Payment: " + paymentMode);
                System.out.println("Amount: " + amount);
                System.out.println(this);
            }
        };

        paymentMethod.pay(amount);
    }
}