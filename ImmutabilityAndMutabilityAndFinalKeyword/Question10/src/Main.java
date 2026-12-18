import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> mutableSkills = new ArrayList<>();
        mutableSkills.add("Java");
        mutableSkills.add("SQL");

        Date mutableDate = new Date();

        StudentProfile profile = new StudentProfile(1001, "Alice Smith", mutableSkills, mutableDate);

        printProfile(profile);

        mutableSkills.add("Python");
        mutableDate.setTime(0);
        printProfile(profile);

        try {
            profile.getSkills().add("Docker");
        } catch (UnsupportedOperationException e) {
            System.out.println("\n[Caught Expected Error] Cannot modify unmodifiable skills list via getter.");
        }

        Date retrievedDate = profile.getEnrollmentDate();
        retrievedDate.setTime(0);

        printProfile(profile);
    }

    private static void printProfile(StudentProfile p) {
        System.out.println("ID: " + p.getStudentId());
        System.out.println("Name: " + p.getName());
        System.out.println("Skills: " + p.getSkills());
        System.out.println("Enrollment Date: " + p.getEnrollmentDate());
    }
}
final class StudentProfile {

    private final int studentId;
    private final String name;
    private final List<String> skills;
    private final Date enrollmentDate;

    StudentProfile(int studentId, String name, List<String> skills, Date enrollmentDate) {

        if (studentId <= 0) {
            throw new IllegalArgumentException("Student ID must be a positive integer.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank.");
        }
        if (skills == null) {
            throw new IllegalArgumentException("Skills list cannot be null.");
        }
        if (enrollmentDate == null) {
            throw new IllegalArgumentException("Enrollment date cannot be null.");
        }

        this.studentId = studentId ;
        this.name = name;
        this.skills =new ArrayList<>(skills);
        this.enrollmentDate = new Date(enrollmentDate.getTime());
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public List<String> getSkills() {
        return List.copyOf(skills);
    }

    public Date getEnrollmentDate() {
        return new Date(enrollmentDate.getTime());
    }

}