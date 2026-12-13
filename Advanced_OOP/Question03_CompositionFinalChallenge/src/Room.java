public class Room {

    private String roomType;
    private Furniture furniture;

    public Room(String roomType, Furniture furniture) {
        this.roomType = roomType;
        this.furniture = furniture;
    }

    public void displayRoom() {
        System.out.println("Room Type : " + roomType);
        furniture.displayFurniture();
    }

    public void cleanRoom() {
        System.out.println("Cleaning " + roomType + "...");
        furniture.cleanFurniture();
    }
}
