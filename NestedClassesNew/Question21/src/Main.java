public class Main {

    public static void main(String[] args) {

        Student student = new Student(85);
        student.displayStudent();
    }
}

class Student {

//    private String nameOfStudent;
    private int marksOfStudent;

    public Student(int marksOfStudent) {
        this.marksOfStudent = marksOfStudent;
    }

    void displayStudent() {

        String name = "Karan";
        int marks = marksOfStudent;

        class Result {

            void display() {

                System.out.println("Name: " + name);
                System.out.println("Marks: " + marks);
            }
        }

        Result result = new Result();
        result.display();
    }
}
