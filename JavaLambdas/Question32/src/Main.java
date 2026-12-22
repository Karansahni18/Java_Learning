public class Main {

    public static void main(String[] args) {

        Child child = new Child();
        child.test();
    }
}
class Parent {

    void show() {
        System.out.println("Parent show()");
    }
}

class Child extends Parent {

    @Override
    void show() {
        System.out.println("Child show()");
    }

    void test() {

        Runnable lambda = () -> {
            // Your code
            System.out.println("Child test()");
            System.out.println("Lambda super.show");
            super.show();
            System.out.println("Lambda show");
            show();
        };

        Runnable anonymous = new Runnable() {
            @Override
            public void run() {
                // Your code
                System.out.println("anonymous show");
                show();
                System.out.println("anonymous super.show");
                Child.super.show();
//                super.show();
            }
        };

        lambda.run();
        anonymous.run();
    }
}