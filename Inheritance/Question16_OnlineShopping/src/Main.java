public class Main {

    public static void main(String[] args) {

        Product product1 = new Electronics(
                "Laptop",
                75000,
                2);

        Product product2 = new Clothing(
                "T-Shirt",
                1200,
                15);

        product1.displayProduct();
        System.out.printf("Final Price : %.2f%n",
                product1.calculateFinalPrice());

        System.out.println();

        product2.displayProduct();
        System.out.printf("Final Price : %.2f%n",
                product2.calculateFinalPrice());
    }
}