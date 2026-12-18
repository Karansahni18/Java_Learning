public class Main {

    public static void main(String[] args) {

        Payment p = new CreditCardPayment();

        p.process();
    }
}
class Payment {

    public final void process() {
        System.out.println("Payment processing");
    }
}

class CreditCardPayment extends Payment {

    public void process(int amount) {
        System.out.println("Credit card: " + amount);
    }

//    @Override
//    public void process() {
//        System.out.println("Credit card");
//    }
}