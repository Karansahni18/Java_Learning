public class Computer {

    private String model = "ROG G17";
    private static String manufacturer = "ASUS";

    static class Info {

        public void printManufacturer() {
            System.out.println(manufacturer);
        }

        public void printModel(Computer computer) {

            System.out.println(computer.model);
        }
    }
}
