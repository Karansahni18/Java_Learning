public class Employee {

    private String name;
    private int age;
    private double salary;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name == null || name.trim().isEmpty()){
            System.out.println("Invalid name");
        } else {
            this.name = name;
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age < 18 || age > 65) {
            System.out.println("Invalid age");
        } else {
            this.age = age;
        }
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary < 0) {
            System.out.println("Invalid salary");
        } else {
            this.salary = salary;
        }
    }

    public void displayEmployee() {
        System.out.println("========== Employee ==========");
        System.out.println("Name    : " + name);
        System.out.println("Age     : " + age);
        System.out.printf("Salary  : ₹%.2f%n", salary);
        System.out.println("==============================");
    }
}
