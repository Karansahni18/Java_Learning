import java.util.*;

public class Main {

    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>(List.of(
                "John",
                "Alice",
                "Bob",
                "Charlie",
                "David"
        ));

        addStudent(students , "Karan");
        printStudent(students);
        System.out.println();
        System.out.println(removeStudent(students , "Karan"));
        System.out.println();


        LinkedList<String> stack = new LinkedList<>();
    }

    public static void addStudent(List<String> students , String student) {
        students.add(student);
    }

    public static boolean removeStudent(List<String> students , String student) {

        ListIterator<String> iterator = students.listIterator();
        while(iterator.hasNext()) {
            String currentStudent = iterator.next();
            if(currentStudent.equals(student)) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    public static boolean searchStudent(List<String> students , String student) {

        ListIterator<String> iterator = students.listIterator();
        while(iterator.hasNext()) {
            String currentStudent = iterator.next();
            if(currentStudent.equals(student)) {
                return true;
            }
        }
        return false;
    }

    public static void printStudent(List<String> students) {

        Iterator<String> iterator = students.iterator();
        while(iterator.hasNext()) {
            String currentStudent = iterator.next();
            System.out.println(currentStudent);
        }
     }
}
