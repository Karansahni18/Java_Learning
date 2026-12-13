public class Keyboard {

    private String type;

    public Keyboard(String type) {
        this.type = type;
    }

    public void displayKeyboard() {
        System.out.println("Keyboard Type : " + type);
    }
}
