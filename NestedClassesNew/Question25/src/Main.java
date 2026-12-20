public class Main {

    public static void main(String[] args) {



        Greeting greeting = new Greeting() {


            @Override
            public void greet() {
                System.out.println("Hello, Karan!");
            }
        };

        greeting.greet();
    }
}
interface Greeting {
    void greet();
}