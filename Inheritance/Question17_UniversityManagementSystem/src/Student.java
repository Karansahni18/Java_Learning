public class Student extends Person{

    private double cgpa;

    public Student(String name, int age, double cgpa) {
        super(name, age);
        this.cgpa = cgpa;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("CGPA   : %.2f%n" , cgpa);
    }

    @Override
    public double calculateReward() {
        return cgpa >= 9.0 ? 50000 : cgpa >= 8.0 ? 25000 : super.calculateReward();
    }
}
