public class Developer extends Employee {
    public Developer(String name, int employeeId) {
        super(name, employeeId);
    }

    @Override
    public void work() {
        System.out.println(getName() + " is writing Java code...");
    }
}
