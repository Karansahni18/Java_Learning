public class Student {

    private String name;
    private int age;
    private double cgpa;

    public Student() {
        this.name = "Unknown";
        this.age = 0;
        this.cgpa = 0.0;
        System.out.println("Default constructor called.");
    }

    public Student(String name, int age, double cgpa) {
        this.name = name;
        this.age = age;
        this.cgpa = cgpa;
        System.out.println("Parameterized constructor called.");
    }

    public void displayStudent() {
        System.out.println("========== Student ==========");
        System.out.println("Name  : " + name);
        System.out.println("Age   : " + age);
        System.out.printf("CGPA  : %.2f%n" ,cgpa);
        System.out.println("=============================");
    }
}
