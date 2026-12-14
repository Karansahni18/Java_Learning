import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Product laptop =
                new Laptop("Dell XPS",70000,5,2);

        Product mobile =
                new Mobile("Samsung S25",50000,7,1);

        Product apple =
                new Apple("Kashmir Apple",200,30,10);

        Product milk =
                new Milk("Amul Milk",60,20,7);

        List<Product> products = new ArrayList<>(List.of(laptop , mobile ,
                apple , milk));

        System.out.println("-".repeat(30));
        printStoreReceipts(products);
        System.out.println("-".repeat(30));
        printStoreInventoiry(products);
        System.out.println("-".repeat(30));
        System.out.printf("Total Inventory Value : %.2f%n" ,
                calculateTotalInventoryValue(products));


    }

    public static void printStoreReceipts(List<Product> products) {

        for(Product product : products) {
            product.printReceipt();
            System.out.println("-".repeat(30));
        }
    }

    public static void printStoreInventoiry(List<Product> products) {

        for(Product product : products) {
            product.displayInfo();
            System.out.println("-".repeat(30));
        }
    }

    public static double calculateTotalInventoryValue(List<Product> products) {

        double total = 0;
        for(Product product : products) {
            total += product.totalInventoryValue();
        }

        return total;
    }
}
