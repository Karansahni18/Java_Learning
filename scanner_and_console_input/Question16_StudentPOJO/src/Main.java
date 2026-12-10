public class Main {

    public static void main(String[] args) {

        Student student = new Student();

        student.setName("Karan");
        student.setAge(22);
        student.setCgpa(8.42);

        System.out.println("Student Details");
        System.out.println("----------------");
        System.out.println("Name : " + student.getName());
        System.out.println("Age  : " + student.getAge());
        System.out.println("CGPA : " + student.getCgpa());
    }
}