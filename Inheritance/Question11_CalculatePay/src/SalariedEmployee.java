public class SalariedEmployee extends Employee {

    private double monthlySalary;

    public SalariedEmployee(String name, String birthDate, String hireDate, double monthlySalary) {
        super(name, birthDate, hireDate);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("Monthly Salary : %.2f%n" , monthlySalary);
    }

    @Override
    public double calculatePay() {

        return monthlySalary;
    }
}
