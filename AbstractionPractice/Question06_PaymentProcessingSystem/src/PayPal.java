public class PayPal extends PaymentMethod{

    private String email;
    private String password;

    public PayPal(String transactionId, String senderName,
                  String receiverName, double amount, String email, String password) {
        super(transactionId, senderName, receiverName, amount);
        this.email = email;
        this.password = password;
    }

    @Override
    protected boolean validatePaymentDetails() {
        return email.contains("@") && password.trim().length() >= 8;
    }

    @Override
    protected void processPayment() {

        System.out.println("Processing PayPal Payment...");
        System.out.println("Logging into PayPal...");
        System.out.println("Payment Successful.");
    }

    public String getEmail() {
        return email;
    }
}
