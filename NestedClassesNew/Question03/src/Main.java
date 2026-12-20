public class Main {

    public static void main(String[] args) {

        University university = new University("NIMS University");

        University.Department department = university.
                new Department("Computer Science");

        department.displayDetails();
    }
}

class University {

    private String universityName;

    public University(String universityName) {
        this.universityName = universityName;
    }

    class Department {

        private String departmentName;
        public Department(String departmentName) {
            this.departmentName = departmentName;
        }

        void displayDetails() {

            System.out.printf("University: %s%n" , universityName);
            System.out.printf("Department: %s%n" , departmentName);
        }
    }
}
