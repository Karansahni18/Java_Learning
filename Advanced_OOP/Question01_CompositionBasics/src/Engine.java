public class Engine {

    private String type;
    private int horsePower;

    public Engine(String type, int horsePower) {
        this.type = type;
        this.horsePower = horsePower;
    }

    public void startEngine() {
        System.out.println("Engine started.");
    }

    public void displayEngine() {

        System.out.println("Engine Type : " + type);
        System.out.println("Horsepower  : " + horsePower);
    }

}
