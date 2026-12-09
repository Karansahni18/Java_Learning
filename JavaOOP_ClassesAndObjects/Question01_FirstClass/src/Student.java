public class Student {

    String name;
    int age;
    double cgpa;

    void displayStudent(){
        System.out.println("========== Student ==========");
        System.out.printf("Name : %s%n", name);
        System.out.printf("Age  : %d%n", age);
        System.out.printf("CGPA : %.2f%n", cgpa);
        System.out.println("=============================");
    }
}
