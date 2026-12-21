public class Main {

    public static void main(String[] args) {

        GenericBox<String> box1 = new GenericBox<>(100);

        GenericBox<Double> box2 = new GenericBox<>("Price");

        GenericBox<Animal> box3 =
                new GenericBox<>("Animal input");
    }
}