interface Employee {
    void display();
}

public class Main {

    public static void main(String[] args) {

        Company company = new Company("Google","Bangalore");
        company.createEmployee();
    }
}

class Company {

    private final String companyName;
    private final String location;

    Company(String companyName, String location) {
        this.companyName = companyName;
        this.location = location;
    }

    void createEmployee() {

        Employee employee = new Employee() {
            @Override
            public void display() {
                System.out.printf("Company: %s%n", companyName);
                System.out.printf("Location: %s%n", location);
            }
        };

        employee.display();
    }
}