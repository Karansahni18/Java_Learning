import java.util.ArrayList;
import java.util.List;

public class TransactionManager {

    private List<PaymentMethod> payments;

    private Receipt receipt;

    public TransactionManager() {
        payments = new ArrayList<>();
        receipt = new Receipt();
    }

    public void addPayment(PaymentMethod payment) {

        if (payment != null) {
            payments.add(payment);
            System.out.println("Payment added.");
        } else {
            System.out.println("Invalid payment.");
        }
    }

    public void processAllPayments() {
        for(PaymentMethod payment: payments) {
            payment.makePayment();
        }
    }

    public void printAllTransactions() {
        for(PaymentMethod payment: payments) {
            payment.displayTransaction();
        }
    }

    public void printAllReceipts() {

        for (PaymentMethod payment : payments) {
            receipt.printReceipt(payment);
        }
    }

    public PaymentMethod findPayment(String transactionId) {
        for(PaymentMethod payment: payments) {
            if(payment.getTransactionId().equals(transactionId)) {
                return payment;
            }
        }

        return null;
    }

    public int getTotalPayments() {
        return payments.size();
    }
}
