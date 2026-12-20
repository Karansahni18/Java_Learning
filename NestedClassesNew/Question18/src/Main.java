public class Main {

    public static void main(String[] args) {

        Company company = new Company();

        Company.Employee employee = new Company.Employee("Karan",
                "Software Engineer", company);

        employee.display();
    }
}

class Company {

    private static String companyName = "Microsoft";
    private String location = "Hyderabad";

    static class Employee {

        private String name;
        private String role;
        private Company company;

        public Employee(String name, String role, Company company) {
            this.name = name;
            this.role = role;
            this.company = company;
        }

        void display() {
            System.out.println("Company: " + companyName);
            System.out.println("Location: " + company.location);
            System.out.println("Employee: " + name);
            System.out.println("Role: " + role);
        }
    }
}