import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[][] marks = {
                {85, 90, 78},
                {70, 88, 95},
                {60, 75, 82}
        };

        System.out.println(marks[0][0]);
        System.out.println(marks[2][2]);
        marks[2][1] = 100;
        System.out.println(marks[2][1]);
        System.out.format("Updated Successfully%n");
        System.out.println(Arrays.deepToString(marks));
        for(int row = 0; row < marks.length; row++) {
            for(int col = 0; col < marks[row].length; col++) {
                System.out.print(marks[row][col] + " ");
            }
            System.out.println();
        }

        int sum = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        int countAbove90 = 0;
        int countBelow75 = 0;

        for(int row = 0; row < marks.length; row++) {
            for(int col = 0; col < marks[row].length; col++) {
                System.out.printf("marks[%d][%d] = %d%n", row, col, marks[row][col]);
                sum += marks[row][col];
                if(marks[row][col] > highest) {
                    highest = marks[row][col];
                }

                if(marks[row][col] < lowest) {
                    lowest = marks[row][col];
                }

                if(marks[row][col] > 90) {
                    countAbove90++;
                }

                if(marks[row][col] < 75) {
                    countBelow75++;
                }
            }
            System.out.println();
        }

        double average = (double) sum / (marks.length * marks.length);

        System.out.println("Total Marks = " + sum);
        System.out.printf("Average Marks = %.2f%n" , average);
        System.out.printf("Highest Marks = %d%n", highest);
        System.out.printf("Lowest Marks = %d%n", lowest);
        System.out.printf("Student Marks above 90 = %d%n", countAbove90);
        System.out.format("Student Marks below75 = %d%n", countBelow75);

        for(int row = 0; row < marks.length; row++) {
            int studentTotal = 0;
            for(int col = 0; col < marks[row].length; col++) {
                System.out.print(marks[row][col] + " ");
                studentTotal += marks[row][col];
            }
            System.out.println();
            System.out.printf("Student %d Total = %d%n", row + 1, studentTotal);
        }

    }
}
