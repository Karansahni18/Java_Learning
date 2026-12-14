public abstract class PaymentMethod {

    private String transactionId;
    private String senderName;
    private String receiverName;
    private double amount;
    private PaymentStatus status;

    public PaymentMethod(String transactionId, String senderName,
                         String receiverName, double amount) {
        this.transactionId = transactionId;
        this.senderName = senderName;
        this.receiverName = receiverName;
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }

        this.amount = amount;
        this.status = PaymentStatus.PENDING;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getSenderName() {
        return senderName;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public double getAmount() {
        return amount;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void displayPaymentDetails() {
        System.out.println("-".repeat(30));
        System.out.println("Transaction ID : " + getTransactionId());
        System.out.println("Sender : " + getSenderName());
        System.out.println("Receiver : " + getReceiverName());
        System.out.printf("Amount : %.2f%n" , getAmount());
        System.out.printf("Status : %s%n", getStatus());
        System.out.println("-".repeat(30));
    }

    public final void makePayment() {

        if (validatePaymentDetails()) {

            processPayment();

            status = PaymentStatus.SUCCESS;

            System.out.println("Payment Successful");

        } else {

            status = PaymentStatus.FAILED;

            System.out.println("Payment Failed");
        }
    }

    protected abstract boolean validatePaymentDetails();

    protected abstract void processPayment();



    public void displayTransaction() {

        System.out.println("-".repeat(35));

        System.out.println("Transaction ID : " + getTransactionId());
        System.out.println("Payment Type   : " + getClass().getSimpleName());
        System.out.println("Sender         : " + getSenderName());
        System.out.println("Receiver       : " + getReceiverName());
        System.out.printf("Amount         : %.2f%n", getAmount());
        System.out.println("Status         : " + getStatus());

        System.out.println("-".repeat(35));
    }
}
