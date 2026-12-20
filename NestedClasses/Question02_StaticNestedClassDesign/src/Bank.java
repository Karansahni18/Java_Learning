public class Bank {

    private static class AccountNumberGenerator{

        private static int accountNumber = 1000;
        public static String nextAccountNumber() {
            accountNumber++;
            return "ACC" + accountNumber;
        }

    }

    public String createAccountNumber() {
        return AccountNumberGenerator.nextAccountNumber();
    }
}
