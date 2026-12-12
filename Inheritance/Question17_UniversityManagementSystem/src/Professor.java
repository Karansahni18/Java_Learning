public class Professor extends Person{

    private double salary;

    public Professor(String name, int age, double salary) {
        super(name, age);
        this.salary = salary;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Salary : " + salary);
    }

    @Override
    public double calculateReward() {
        return (salary / 100) * 10;
    }
}
