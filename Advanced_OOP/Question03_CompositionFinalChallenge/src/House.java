public class House {

    private String address;
    private Room room;

    public House(String address, Room room) {
        this.address = address;
        this.room = room;
    }

    public void showHouse() {

        System.out.println("========== " + getClass().getSimpleName() + " ==========");
        System.out.println("Address   : " + address);
        System.out.println();
        room.displayRoom();
        System.out.println("===========================");
    }

    public void cleanHouse() {
        System.out.println("Cleaning House...");
        room.cleanRoom();
        System.out.println("House cleaned successfully.");
    }
}
