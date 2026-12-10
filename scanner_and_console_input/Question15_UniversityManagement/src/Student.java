public class Student {

    private String name;
    private static String university = "Unknown";
    private static int studentCount;

    public Student(String name) {
        this.name = name;
        studentCount++;
    }

    public static void changeUniversity(String university) {
        if(university == null || university.isBlank()) {
            System.out.println("Invalid university name.");
            return;
        }

        Student.university = university;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public void displayStudent() {
        System.out.println("========== Student ==========");
        System.out.println("Name       : " + name);
        System.out.println("University : " + university);
        System.out.println("=============================");
    }
}
