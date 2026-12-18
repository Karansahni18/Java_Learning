public class Main {

    public static void main(String[] args) {

        Course[] courses = {
                new Course("Java"),
                new Course("DBMS")
        };

        Student s1 = new Student("Karan", courses);
        Student s2 = new Student(s1);

        s2.getCourses()[0].setName("Python");

        System.out.println(s1.getCourses()[0].getName());
        System.out.println(s2.getCourses()[0].getName());
    }
}
class Course {

    private String name;

    public Course(String name) {
        this.name = name;
    }

    public Course(Course other) {
        this.name = other.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
class Student {

    private String studentName;
    private Course[] courses;

    public Student(String studentName, Course[] courses) {
        this.studentName = studentName;
        if (courses != null) {
            this.courses = new Course[courses.length];
            for (int i = 0; i < courses.length; i++) {
                this.courses[i] = new Course(courses[i]);
            }
        } else {
            this.courses = null;
        }
    }

    public Student(Student other) {
        this.studentName = other.studentName;
        if (other.courses == null) {
            this.courses = null;
        } else {
            this.courses = new Course[other.courses.length];
            for (int i = 0; i < other.courses.length; i++) {
                this.courses[i] = new Course(other.courses[i]);
            }
        }
    }

    public Course[] getCourses() {
        Course[] copy = new Course[courses.length];

        for (int i = 0; i < courses.length; i++) {
            copy[i] = new Course(courses[i]);
        }

        return copy;
    }
}