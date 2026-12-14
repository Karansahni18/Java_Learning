public class CreditCard extends PaymentMethod {

    private String cardNumber;
    private String cardHolderName;
    private String cvv;

    public CreditCard(String transactionId, String senderName, String receiverName,
                      double amount, String cardNumber, String cardHolderName, String cvv) {
        super(transactionId, senderName, receiverName, amount);
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.cvv = cvv;
    }

    @Override
    protected boolean validatePaymentDetails() {

        return cardNumber.matches("\\d{16}")
                && cvv.matches("\\d{3}");
    }

    @Override
    protected void processPayment() {

        System.out.println("Processing Credit Card Payment");
        System.out.println("Payment Authorized.");
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCardHolderName() {
        return cardHolderName;
    }


}
