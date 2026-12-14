public class Main {

    public static void main(String[] args) {

        TransactionManager manager = new TransactionManager();

        PaymentMethod creditCard = new CreditCard(
                "TXN001",
                "Karan",
                "Amazon",
                2500,
                "1234567890123456",
                "Karan Sahni",
                "123"
        );

        PaymentMethod upi = new UPI(
                "TXN002",
                "Rahul",
                "Flipkart",
                1800,
                "rahul@oksbi",
                "4567"
        );

        PaymentMethod paypal = new PayPal(
                "TXN003",
                "Ayush",
                "Steam",
                3200,
                "ayush@gmail.com",
                "Password123"
        );

        PaymentMethod bankTransfer = new BankTransfer(
                "TXN004",
                "Aman",
                "NIMS University",
                15000,
                "123456789012",
                "SBIN0001234",
                "State Bank of India"
        );

        // Add Payments
        manager.addPayment(creditCard);
        manager.addPayment(upi);
        manager.addPayment(paypal);
        manager.addPayment(bankTransfer);

        System.out.println("\n========== ALL TRANSACTIONS ==========\n");
        manager.printAllTransactions();

        System.out.println("\n========== PROCESSING PAYMENTS ==========\n");
        manager.processAllPayments();

        System.out.println("\n========== RECEIPTS ==========\n");
        manager.printAllReceipts();

        System.out.println("\n========== SEARCH PAYMENT ==========\n");

        PaymentMethod payment = manager.findPayment("TXN003");

        if (payment != null) {
            System.out.println("Payment Found");
            payment.displayTransaction();
        } else {
            System.out.println("Payment Not Found");
        }

        System.out.println("\n========== SUMMARY ==========\n");
        System.out.println("Total Payments : " + manager.getTotalPayments());
    }
}