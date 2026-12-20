public class Main {

    public static void main(String[] args) {

        University university1 = new University("NIMS University");
        University.Department department1 = new University.
                Department("Computer Science",university1);
        department1.displayDetails();

        University university2 = new University("ABC University");
        University.Department department2 = new University.
                Department("Mechanical Engineering",university2);
        department2.displayDetails();
    }
}

class University {

    private String universityName;
    private static String accreditation = "NAAC A+";

    public University(String universityName) {
        this.universityName = universityName;
    }

    static class Department {

        private String departmentName;
        private University university;

        public Department(String departmentName, University university) {
            this.departmentName = departmentName;
            this.university = university;
        }

        void displayDetails() {

            System.out.printf("University: %s%n", university.universityName);
            System.out.printf("Accreditation: %s%n", accreditation);
            System.out.printf("Department: %s%n", departmentName);
            System.out.println();
        }
    }
}