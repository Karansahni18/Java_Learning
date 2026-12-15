public class Main {

    public static void main(String[] args) {

        int[][] marks = {
                {85, 92, 78, 90},
                {76, 88, 91, 84},
                {95, 89, 93, 97},
                {67, 72, 70, 75}
        };

        printMatrix(marks);
        printStudentTotals(marks);
        printSubjectTotals(marks);
        printHighestLowest(marks);
        findTopper(marks);
        findWeakestStudent(marks);
        searchMarks(marks, 91);
        printNeighbors(marks, 2, 2);
        transpose(marks);
        isSymmetric2(marks);
        printDiagonal(marks);
        secondHighestMark(marks);
        studentsAbove90(marks);
        studentsAboveClassAverage(marks);
        hardestSubject(marks);
        reportCard(marks);

    }

    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void printStudentTotals(int[][] matrix) {

        for(int i = 0; i < matrix.length; i++) {
            int total = 0;
            for(int j = 0; j < matrix[i].length; j++) {
                total += matrix[i][j];
            }
            double average = (double) total / matrix[i].length;
            System.out.printf("Student %d Total is %d%n" , i + 1 , total);
            System.out.printf("Student %d Average is %.2f%n" , i + 1 , average);
        }

    }

    public static void printSubjectTotals(int[][] matrix) {

        for (int col = 0; col < matrix[0].length; col++) {

            int total = 0;

            for (int row = 0; row < matrix.length; row++) {

                total += matrix[row][col];

            }


            double average = (double) total / matrix[col].length;
            System.out.printf("Subject %d Total is %d%n", col + 1, total);
            System.out.printf("Subject %d Average is %.2f%n", col + 1, average);
        }
    }

    public static void printHighestLowest(int[][] matrix) {
        int highest = matrix[0][0];
        int lowest = matrix[0][0];
        int highRow = 0;
        int lowRow = 0;
        int highColumn = 0;
        int lowColumn = 0;
        for(int i = 0; i < matrix.length; i++) {
            for(int j = 0; j < matrix[i].length; j++) {
                if(matrix[i][j] > highest) {
                    highest = matrix[i][j];
                    highRow = i;
                    highColumn = j;
                }

                if(matrix[i][j] < lowest) {
                    lowest = matrix[i][j];
                    lowRow = i;
                    lowColumn = j;
                }
            }
        }
        System.out.printf("Highest : %d%n", highest);
        System.out.printf("Student : %d%n", highRow + 1);
        System.out.printf("Subject : %d%n", highColumn + 1);
        System.out.printf("Lowest  : %d%n" , lowest);
        System.out.printf("Student : %d%n", lowRow + 1);
        System.out.printf("Subject : %d%n", lowColumn + 1);
    }

    public static void findTopper(int[][] matrix) {

        int topper = matrix[0][0];
        int topperRow = 0;
        for(int i = 0; i < matrix.length; i++) {
            for(int j = 0; j < matrix[i].length; j++) {
                if(matrix[i][j] > topper) {
                    topper = matrix[i][j];
                    topperRow = i;
                }
            }
        }

        System.out.format("Student %d is Topper who scored %d%n", topperRow + 1, topper);
    }

    public static void findWeakestStudent(int[][] matrix) {

        int weakest = matrix[0][0];
        int weakestRow = 0;
        for(int i = 0; i < matrix.length; i++) {
            for(int j = 0; j < matrix[i].length; j++) {
                if(matrix[i][j] < weakest) {
                    weakest = matrix[i][j];
                    weakestRow = i;
                }
            }
        }

        System.out.format("Student %d is Weakest who scored %d%n", weakestRow + 1, weakest);
    }

    public static void searchMarks(int[][] matrix , int target) {

        for(int i = 0; i < matrix.length; i++) {
            for(int j = 0; j < matrix[i].length; j++) {
                if(matrix[i][j] == target) {
                    System.out.format("Found%n");
                    System.out.format("Student : %d%n" , i  + 1);
                    System.out.format("Subject : %d%n" , j + 1);
                    break;
                }
            }
        }
    }

    public static void printNeighbors(int[][] matrix , int row , int col) {

        System.out.format("Current Marks: %d%n" , matrix[row][col]);
        if(row - 1 >= 0) {
            System.out.format("Top Marks: %d%n" , matrix[row - 1][col]);
        } else {
            System.out.format("No top marks found%n");
        }

        if(row + 1 <= matrix.length - 1) {
            System.out.format("Bottom Marks: %d%n" , matrix[row + 1][col]);
        } else {
            System.out.format("No Bottom marks found%n");
        }

        if(col - 1 >= 0) {
            System.out.format("Left Marks: %d%n" , matrix[row][col - 1]);
        } else {
            System.out.format("No Left marks found%n");
        }

        if(col + 1 <= matrix[row].length - 1) {
            System.out.format("Right Marks: %d%n" , matrix[row][col + 1]);
        } else {
            System.out.format("No Right marks found%n");
        }
    }

    public static void printDiagonal(int[][] matrix) {

        System.out.print("Main Diagonal : ");
        for (int row = 0; row < matrix.length; row++) {
            for (int col = row; col <= row; col++) {
                System.out.print(matrix[row][col] + " ");
            }
        }
        System.out.println();

        System.out.print("Secondary Diagonal : ");
        for (int row = 0; row < matrix.length; row++) {
            for (int col = matrix[row].length - row - 1; col >= matrix[row].length - row - 1; col--) {
                System.out.print(matrix[row][col] + " ");
            }
        }
    }

    public static boolean isSymmetric(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix[i].length; j++) {
                if (matrix[i][j] != matrix[j][i]) {
//                    System.out.println("Not symmetric");
                    return false;
                }
            }
        }

        return true;
    }

    public static void isSymmetric2(int[][] matrix) {
        if(isSymmetric(matrix)) {
            System.out.println("Matrix is Symmetric");
        } else {
            System.out.println("Matrix is not symmetric");
        }
    }

    public static void transpose(int[][] matrix) {

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[j][i] + " ");
            }
            System.out.println();
        }
    }


    public static void secondHighestMark(int[][] marks) {

        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int row = 0; row < marks.length; row++) {

            for (int col = 0; col < marks[row].length; col++) {

                int current = marks[row][col];

                if (current > highest) {

                    secondHighest = highest;
                    highest = current;

                } else if (current > secondHighest && current < highest) {

                    secondHighest = current;

                }

            }

        }

        System.out.println("Highest : " + highest);
        System.out.println("Second Highest : " + secondHighest);
    }

    public static void studentsAbove90(int[][] marks) {

        for (int row = 0; row < marks.length; row++) {

            int count = 0;

            for (int col = 0; col < marks[row].length; col++) {

                if (marks[row][col] > 90) {
                    count++;
                }

            }

            if (count >= 2) {
                System.out.println("Student " + (row + 1));
            }

        }

    }

    public static void studentsAboveClassAverage(int[][] marks) {

        int total = 0;
        int count = 0;

        for (int row = 0; row < marks.length; row++) {

            for (int col = 0; col < marks[row].length; col++) {

                total += marks[row][col];
                count++;

            }

        }

        double classAverage = (double) total / count;

        System.out.println("Class Average : " + classAverage);

        for (int row = 0; row < marks.length; row++) {

            int studentTotal = 0;

            for (int col = 0; col < marks[row].length; col++) {

                studentTotal += marks[row][col];

            }

            double studentAverage = (double) studentTotal / marks[row].length;

            if (studentAverage > classAverage) {

                System.out.printf(
                        "Student %d Average = %.2f%n",
                        row + 1,
                        studentAverage
                );

            }

        }

    }
    public static void hardestSubject(int[][] marks) {

        double lowestAverage = Double.MAX_VALUE;
        int hardestSubject = 0;

        for (int col = 0; col < marks[0].length; col++) {

            int total = 0;

            for (int row = 0; row < marks.length; row++) {

                total += marks[row][col];

            }

            double average = (double) total / marks.length;

            if (average < lowestAverage) {

                lowestAverage = average;
                hardestSubject = col;

            }

        }

        System.out.println("Hardest Subject : " + (hardestSubject + 1));
        System.out.printf("Average : %.2f%n", lowestAverage);

    }

    public static void reportCard(int[][] marks) {

        for (int row = 0; row < marks.length; row++) {

            int total = 0;
            int highest = Integer.MIN_VALUE;
            int lowest = Integer.MAX_VALUE;

            for (int col = 0; col < marks[row].length; col++) {

                int current = marks[row][col];

                total += current;

                if (current > highest) {
                    highest = current;
                }

                if (current < lowest) {
                    lowest = current;
                }

            }

            double average = (double) total / marks[row].length;

            char grade;

            if (average >= 90)
                grade = 'A';
            else if (average >= 80)
                grade = 'B';
            else if (average >= 70)
                grade = 'C';
            else
                grade = 'D';

            System.out.println("=========================");
            System.out.println("Student " + (row + 1));
            System.out.println("Total : " + total);
            System.out.printf("Average : %.2f%n", average);
            System.out.println("Highest : " + highest);
            System.out.println("Lowest : " + lowest);
            System.out.println("Grade : " + grade);
            System.out.println("=========================");
        }

    }
}
