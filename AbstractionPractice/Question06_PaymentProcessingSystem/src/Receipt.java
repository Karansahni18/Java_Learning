public class Receipt {

    public void printReceipt(PaymentMethod payment) {

        System.out.println("=".repeat(20) + " RECEIPT " + "=".repeat(20));

        System.out.println("Transaction : " + payment.getTransactionId());
        System.out.println("Sender      : " + payment.getSenderName());
        System.out.println("Receiver    : " + payment.getReceiverName());
        System.out.printf("Amount      : %.2f%n", payment.getAmount());
        System.out.println("Status      : " + payment.getStatus());

        System.out.println("=".repeat(48));
    }
}