import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> students = new ArrayList<>(
                List.of("Karan", "Rahul", "Priya", "Amit", "Neha")
        );

        List<String> teachers = getStudentRange(students);

        System.out.println(students);
        System.out.println(teachers);
        teachers.set(0, "Rohit");
        System.out.println();
        System.out.println(students);
        System.out.println(teachers);
        students.remove(2);
        System.out.println(students);
        System.out.println(teachers);


    }

    public static List<String> getStudentRange(List<String> students) {

        return (students.subList(1,4));
    }
}
