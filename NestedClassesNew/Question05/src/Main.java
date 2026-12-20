public class Main {

    public static void main(String[] args) {

        Company company1 = new Company("Google");
        Company.Employee employee1 = company1.new Employee("Karan");
        employee1.displayDetails();

        Company company2 = new Company("Microsoft");
        Company.Employee employee2 = company2.new Employee("Rahul");
        employee2.displayDetails();
    }
}

class Company {

    private String companyName;

    public Company(String companyName) {
        this.companyName = companyName;
    }

    class Employee {

        private String employeeName;
        public Employee(String employeeName) {
            this.employeeName = employeeName;
        }

        void displayDetails() {
            System.out.printf("Company : %s%n" ,companyName);
            System.out.printf("Employee: %s%n" , employeeName);
        }
    }
}
