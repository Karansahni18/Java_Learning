public class Drink {

    private String name;
    private double price;

    public Drink(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public void displayDrink() {
        System.out.println("Drink Name  : " + name);
        System.out.printf("Drink Price : %.2f%n" , price);
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }
}
