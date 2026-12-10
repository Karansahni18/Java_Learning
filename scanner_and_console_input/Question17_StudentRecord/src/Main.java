public class Main {

    public static void main(String[] args) {

        Student student1 = new Student("Karan", 22, 8.42);
        Student student2 = new Student("Rahul", 21, 8.90);

        System.out.println(student1);
        System.out.println(student2);

        System.out.println();

        System.out.println("Name : " + student1.name());
        System.out.println("Age  : " + student1.age());
        System.out.println("CGPA : " + student1.cgpa());

        System.out.println();

        System.out.println(student1.equals(student2));

        Student student3 = new Student("Karan", 22, 8.42);

        System.out.println(student1.equals(student3));
    }
}