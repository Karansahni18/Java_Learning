public class Manager extends Employee{
    public Manager(String name, int employeeId) {
        super(name, employeeId);
    }

    @Override
    public void work() {

        System.out.println(getName() + " is conducting meetings...");
    }
}
