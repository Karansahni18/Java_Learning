public interface PaymentValidator {

    static boolean validateAmount(double amount) {

        return amount > 0;
    }

    static boolean validateTransactionId(String transactionId) {

        return !transactionId.isBlank();
    }
}
