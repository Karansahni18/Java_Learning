public class Main {

    public static void main(String[] args) {

        Worker worker = new Worker("Karan", "01/01/2025");

        Employee employee = new Employee(
                "Rahul",
                "15/03/2024",
                "10/01/2025");

        worker.displayInfo();

        System.out.println();

        employee.displayInfo();
    }
}