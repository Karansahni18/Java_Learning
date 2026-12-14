public class UPI extends PaymentMethod{

    private String upiId;
    private String upiPin;

    public UPI(String transactionId, String senderName,
               String receiverName, double amount, String upiId, String upiPin) {
        super(transactionId, senderName, receiverName, amount);
        this.upiId = upiId;
        this.upiPin = upiPin;
    }

    @Override
    protected boolean validatePaymentDetails() {

        return upiId.contains("@")
                && upiPin.matches("\\d{4}");    }

    @Override
    protected void processPayment() {

        System.out.println("Processing UPI Payment...");
        System.out.println("Verifying UPI ID...");
        System.out.println("Payment Successful.");
    }

    public String getUpiId() {
        return upiId;
    }
}
