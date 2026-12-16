public enum PaymentStatus {

    PENDING("Waiting...") ,
    PAID("Payment Successful") ,
    FAILED("Try Again");

    private final String message;

    PaymentStatus(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
