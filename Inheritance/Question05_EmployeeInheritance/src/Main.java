public class Main {

    public static void main(String[] args) {

        Employee employee = new Employee("Karan", 50000);

        Manager manager = new Manager("Rahul", 90000, "IT");

        Developer developer = new Developer("Ayush", 75000, "Java");

        employee.displayInfo();

        System.out.println();

        manager.displayInfo();

        System.out.println();

        developer.displayInfo();
    }
}