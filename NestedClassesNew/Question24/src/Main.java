public class Main {

    public static void main(String[] args) {

        Company company = new Company("Google", "Bangalore");

        company.createEmployee("Karan","Backend Developer");
    }
}

class Company {

    private final String companyName;
    private final String location;

    public Company(String companyName, String location) {
        this.companyName = companyName;
        this.location = location;
    }

    void createEmployee(String name, String role) {

        class Employee {

            private String name;
            private String role;

            public Employee(String name, String role) {
                this.name = name;
                this.role = role;
            }

            void display() {
                System.out.printf("Company: %s%n", companyName);
                System.out.printf("Location: %s%n", location);
                System.out.printf("Employee: %s%n", name);
                System.out.printf("Role: %s%n", role);
            }
        }

        Employee employee = new Employee(name, role);
        employee.display();

    }
}
