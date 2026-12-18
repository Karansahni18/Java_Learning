import java.util.List;

public class Main {

    public static void main(String[] args) {

    }
}

final class EmployeeProfile {

    private final int employeeId;
    private final String name;
    private final List<String> skills;

    public EmployeeProfile(int employeeId, String name, List<String> skills) {
        this.employeeId = employeeId;
        this.name = name;
        this.skills = skills == null ? List.of() : List.copyOf(skills);
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public List<String> getSkills() {
        return skills;
    }
}