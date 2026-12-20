public class Main {

    public static void main(String[] args) {

        Company company = new Company("Google");
        Company.Employee employee = company.new Employee("Karan");

        employee.detailPrint();
    }
}

class Company {

    private String companyName;
    private String location;

    public Company(String companyName) {
        this(companyName,"Not specified");
    }

    public Company(String companyName, String location) {
        this.companyName = companyName;
        this.location = location;
    }

    class Employee {

        private String name;
        private String role;

        public Employee(String name) {
            this(name,"Intern");
        }

        public Employee(String name, String role) {
            this.name = name;
            this.role = role;
        }

        void detailPrint() {

            System.out.printf("Company: %s%n" , companyName);
            System.out.printf("Location: %s%n" , location);
            System.out.printf("Employee: %s%n" , name);
            System.out.printf("Role: %s%n" , role);
        }
    }
}
