public class Employee extends Worker{

    private String hireDate;

    public Employee(String name, String birthDate, String hireDate) {
        super(name, birthDate);
        this.hireDate = hireDate;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Hire Date      : " + hireDate);
    }

    public double calculatePay(){

        return 0;
    }
}


