public class Main {

    public static void main(String[] args) {

        Employee employee = new Employee();
        employee.display();
    }
}

class Employee {

    void display() {

        int salary = 50000;
//        salary = salary + salary;

        class Salary {

            void displaySalary() {
                System.out.println("Salary:" + salary);
            }
        }

        Salary salary1 = new Salary();
        salary1.displaySalary();
    }
}