public class Main {

    public static void main(String[] args) {

        SingleAction lambda1 = () -> System.out.println("Execute");
//        MultipleActions lambda2 = () -> {
//            System.out.println("Hello World");
//        };
        MultipleActions anonymous1 = new MultipleActions() {

            private int count = 0;
            @Override
            public void execute() {
                count++;
                System.out.println("Execute: " + count);
            }

            @Override
            public void cancel() {
                count--;
                System.out.println("Cancel: " + count);
            }
        };

        lambda1.execute();
        anonymous1.execute();
        anonymous1.cancel();
    }
}
interface SingleAction {
    void execute();
}

interface MultipleActions {
    void execute();
    void cancel();
}