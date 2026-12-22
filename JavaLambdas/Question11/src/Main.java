public class Main {

    public static void main(String[] args) {

        User user = new User("Karan");
        user.demonstrate();
    }
}

class User {

    private String name;

    public User(String name) {
        this.name = name;
    }

    void demonstrate() {

        Runnable lambda = () -> System.out.println("lambda: " + this.name);

        Runnable anonymous = new Runnable() {
            private String name = "Anonymous";

            public void run() {
                System.out.println("Anonymous: " + this.name);
            }
        } ;

        lambda.run();
        anonymous.run();
    }
}