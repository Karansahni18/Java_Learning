public class Main {

    public static void main(String[] args) {

        Payment.Processor processor = new UPIProcessor();
        processor.process();

        Payment.SecureProcessor secureProcessor = new UPIProcessor();
        secureProcessor.authenticate();
    }
}
interface Payment {

    interface Processor {
        void process();
    }

    interface SecureProcessor extends Processor {
        void authenticate();
    }
}

class UPIProcessor implements Payment.SecureProcessor {


    @Override
    public void authenticate() {
        System.out.println("Authenticating UPI");
    }

    @Override
    public void process() {
        System.out.println("Processing payment");
    }
}