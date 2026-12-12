public class Main {

    public static void main(String[] args) {

        Student student1 = new Student("Karan", 22);
        Student student2 = new Student("Karan", 22);
        Student student3 = student1;

        System.out.println(student1 == student2);
        System.out.println(student1.equals(student2));

        System.out.println();

        System.out.println(student1 == student3);
        System.out.println(student1.equals(student3));
    }
}