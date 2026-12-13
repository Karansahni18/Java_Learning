public class Furniture {

    private String material;
    private int numberOfItems;

    public Furniture(String material, int numberOfItems) {
        this.material = material;
        this.numberOfItems = numberOfItems;
    }

    public void displayFurniture() {

        System.out.println("Material        : " + material);
        System.out.println("Furniture Items : " + numberOfItems);
    }

    public void cleanFurniture() {

        System.out.println("Cleaning Furniture...");
    }
}
