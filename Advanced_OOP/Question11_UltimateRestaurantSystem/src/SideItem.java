public class SideItem {

    private String name;
    private double price;

    public SideItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public void displaySide() {
        System.out.println("Side Name  : " + name);
        System.out.printf("Side Price : %.2f%n" , price);
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }
}
