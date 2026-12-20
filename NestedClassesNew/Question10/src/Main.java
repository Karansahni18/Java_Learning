public class Main {

    public static void main(String[] args) {

        University university = new University("NIMS University", "Jaipur");

        University.Student student = university.new Student("Karan", 101);

        student.displayDetails();
    }
}

class University {

    private String name;
    private String city;

    public University(String name, String city) {
        this.name = name;
        this.city = city;
    }



    class Student {

        private String studentName;
        private int rollNumber;

        public Student(String studentName, int rollNumber) {
            this.studentName = studentName;
            this.rollNumber = rollNumber;
        }

        void displayDetails() {

            System.out.printf("University: %s%n", name);
            System.out.printf("City: %s%n", city);
            System.out.printf("Student: %s%n", studentName);
            System.out.printf("Roll Number: %s%n", rollNumber);
        }
    }
}
