public class Bird implements Flyable {

    @Override
    public void fly() {

        System.out.println(getClass().getSimpleName() + " is flying...");
    }
}

class Airplane implements Flyable{

    @Override
    public void fly() {
        System.out.println(getClass().getSimpleName() + " is flying...");
    }
}
