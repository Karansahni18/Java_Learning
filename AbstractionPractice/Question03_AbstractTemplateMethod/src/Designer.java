public class Designer extends Employee{
    public Designer(String name, int employeeId) {
        super(name, employeeId);
    }

    @Override
    public void work() {
        System.out.println(getName() + " is designing user interface...");
    }
}
