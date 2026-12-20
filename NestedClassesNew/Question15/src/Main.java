public class Main {

    public static void main(String[] args) {

        Company.Employee employee = new Company.Employee();

        employee.display();
    }
}

class Company {

    private static String companyName = "Google";

    static class Employee {

        void display() {
            System.out.println("Company: " + companyName);
        }
    }
}
