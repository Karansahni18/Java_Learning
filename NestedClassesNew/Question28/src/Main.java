interface Task {
    void execute();
}

public class Main {

    public static void main(String[] args) {


        Employee employee = new Employee();

        employee.process("Karan");
    }
}

class Employee {

    private String company = "Google";

    void process(String name) {

        String role = "Backend Developer";

        Task task = new Task() {
            @Override
            public void execute() {
                System.out.println("Company: " + company);
                System.out.println("Employee: " + name);
                System.out.println("Role: " + role);
                System.out.println(this);
            }
        };

        task.execute();
    }
}
