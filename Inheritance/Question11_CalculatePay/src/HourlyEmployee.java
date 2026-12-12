public class HourlyEmployee extends Employee {

    private double hourlyRate;
    private int hoursWorked;

    public HourlyEmployee(String name, String birthDate, String hireDate,
                          double hourlyRate, int hoursWorked) {
        super(name, birthDate, hireDate);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("Hourly Rate    : %.2f%n", hourlyRate);
        System.out.println("Hours Worked   : " + hoursWorked);
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }
}
