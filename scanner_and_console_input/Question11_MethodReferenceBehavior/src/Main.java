public class Main {

    public static void main(String[] args) {

        Student student = new Student("Karan", 8.5);

        System.out.println("Before Method Call:");
        student.display();

        System.out.println();

        updateStudent(student);

        System.out.println();

        System.out.println("After Method Call:");
        student.display();
    }

    public static void updateStudent(Student student) {

//        student.setName("Rahul");
//        student.setCgpa(9.8);

        student = new Student("Rahul", 9.8);

    }
}