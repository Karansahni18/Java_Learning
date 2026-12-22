public class Main {

    public static void main(String[] args) {

        Counter counter = new Counter();
        counter.test();
    }
}

class Counter {

    private int count = 10;

    public void test() {

        int increment = 5;
//        increment++;

        Runnable lambda = () -> {
            count++;
            System.out.println("Lambda count: " + count);
            System.out.println("Lambda this: " + this.getClass().getName());
            System.out.println("Lambda this.count: " + this.count);
            System.out.println("increment: " + increment);
        };

        Runnable anonymous = new Runnable() {

            private int count = 20;

            @Override
            public void run() {
                count++;
                System.out.println("Anonymous count: " + count);
                System.out.println("Anonymous this: " + this.getClass().getName());
                System.out.println("Anonymous this.count: " + this.count);
                System.out.println("Enclosing Class object: " + Counter.this.count);
                System.out.println("increment: " + increment);
            }
        };

        lambda.run();
        anonymous.run();

        System.out.println("Outer count: " + count);
    }
}