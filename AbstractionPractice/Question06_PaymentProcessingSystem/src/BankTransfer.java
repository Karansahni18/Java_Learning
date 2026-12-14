public class BankTransfer extends PaymentMethod{

    private String accountNumber;

    private String ifscCode;

    private String bankName;

    public BankTransfer(String transactionId, String senderName, String receiverName,
                        double amount, String accountNumber,
                        String ifscCode, String bankName) {
        super(transactionId, senderName, receiverName, amount);
        this.accountNumber = accountNumber;
        this.ifscCode = ifscCode;
        this.bankName = bankName;
    }

    @Override
    protected boolean validatePaymentDetails() {
        return accountNumber.matches("\\d{10,18}")
                && ifscCode.length() == 11
                && !bankName.isBlank();
    }

    @Override
    protected void processPayment() {

        System.out.println("Processing Bank Transfer...");
        System.out.println("Verifying Account...");
        System.out.println("Transfer Successful.");

    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getBankName() {
        return bankName;
    }
}
