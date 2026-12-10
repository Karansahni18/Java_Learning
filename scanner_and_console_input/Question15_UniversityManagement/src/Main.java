public class Main {

    public static void main(String[] args) {

        Student student1 = new Student("Karan");
        Student student2 = new Student("Rahul");
        Student student3 = new Student("Ayush");

        student1.displayStudent();
        student2.displayStudent();
        student3.displayStudent();

        System.out.println();

        Student.changeUniversity("NIMS University");
//        Student.changeUniversity(null);

        student1.displayStudent();
        student2.displayStudent();
        student3.displayStudent();

        System.out.println();

        System.out.println("Total Students : " + Student.getStudentCount());
    }
}