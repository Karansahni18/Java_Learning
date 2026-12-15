import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter how many students ? ");
        int numberOfStudents = scanner.nextInt();
        int[] marks = new int[numberOfStudents];
        int totalMarks = 0;
        int bonus = 0;
        int counter = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        for(int i = 0; i < numberOfStudents; i++) {
            System.out.printf("Enter Mark %d : %n" , i + 1);
            marks[i] = scanner.nextInt();
            totalMarks += marks[i];
            if(marks[i] > highest) {
                highest = marks[i];
            }
            if(marks[i] < lowest) {
                lowest = marks[i];
            }
            if(i == 1 || i == 4) {
                bonus += marks[i];
                counter++;
            }
        }

        double average = (double) totalMarks / numberOfStudents;

        System.out.println("\n========== Report ==========");

        for (int i = 0; i < marks.length; i++) {
            System.out.println("Student " + (i + 1) + " : " + marks[i]);
        }

        System.out.println("----------------------------");
        System.out.println("Total Marks   : " + totalMarks);
        System.out.printf("Average       : %.2f%n", average);
        System.out.println("Highest Mark  : " + highest);
        System.out.println("Lowest Mark   : " + lowest);

        System.out.println("\nStudents Above Average");

        for (int i = 0; i < marks.length; i++) {
            if (marks[i] > average) {
                System.out.println("Student " + (i + 1));
            }
        }
    }
}
