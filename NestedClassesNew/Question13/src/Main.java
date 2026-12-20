public class Main {

    public static void main(String[] args) {

        Company company = new Company();
        Company.Employee employee = company.new Employee();

        employee.displayCompanyDetails();
    }
}

class Company {

    private String companyName = "Google";
    protected String department = "Engineering";
    String location = "Bangalore";       // package-private
    public String country = "India";

    class Employee {

        void displayCompanyDetails() {
            System.out.println("Company: " + companyName);
            System.out.println("Department: " + department);
            System.out.println("Location: " + location);
            System.out.println("Country: " + country);
        }
    }
}