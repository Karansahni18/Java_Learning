public class Main {

    public static void main(String[] args) {

        Flyable bird = new Bird();
        Flyable airplane = new Airplane();

        bird.fly();
        airplane.fly();
        System.out.println(Flyable.MAX_ALTITUDE);
    }
}
