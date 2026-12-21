public class Employee implements Entity{

    private String id;
    private String name;
    private String department;


    @Override
    public String getId() {
        return this.id;
    }

    public Employee(String id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }
}
