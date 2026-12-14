public abstract class Employee {

    private String name;

    private int employeeId;

    public Employee(String name , int employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void arrive() {
        System.out.println(getName() + " arrived at office");
    }

    public void leave(){
        System.out.println(getName() + " left office");
    }

    public abstract void work();

    public final void startWorkDay() {

        arrive();
        work();
        leave();
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void printEmployeeInfo() {
        System.out.printf("Name : %s%n" , getName());
        System.out.printf("ID   : %s%n" , getEmployeeId());
    }
}
