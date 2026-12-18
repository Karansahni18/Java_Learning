class Employee {

    private final int employeeId;
    private final String department;

    Employee(int employeeId, boolean isEngineering) {
        this.employeeId = employeeId;

        if (isEngineering) {
            department = "Engineering";
        } else {
            department = "Sales";
        }
    }

    Employee(int employeeId) {
        this.employeeId = employeeId;
        this.department = "Unknown";
    }
}