public class Main {

    public static void main(String[] args) {

        Employee manager = new Manager(
                "Karan",
                90000,
                15);

        Employee developer = new Developer(
                "Rahul",
                80000,
                5);

        manager.displayInfo();
        System.out.printf("Bonus     : %.2f%n", manager.calculateBonus());

        System.out.println();

        developer.displayInfo();
        System.out.printf("Bonus     : %.2f%n", developer.calculateBonus());
    }
}