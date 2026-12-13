public class Main {

    public static void main(String[] args) {

        Furniture furniture =
                new Furniture("Wood", 4);

        Room room =
                new Room("Bedroom", furniture);

        House house =
                new House("221B Baker Street", room);

        house.showHouse();

        System.out.println();

        house.cleanHouse();
    }
}