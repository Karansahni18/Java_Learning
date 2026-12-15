public class Main {

    public static void main(String[] args) {

        int[][] marks = {
                {85, 90, 78, 88},
                {70, 88, 95, 91},
                {60, 75, 82, 79},
                {95, 92, 89, 97}
        };

        printTotalMarks(marks);
        printAverageMarks(marks);
        printTotalSubjectMarks(marks);
        printHighestLowestStudentMarks(marks);
        printHighestLowestSubjectMarks(marks);
        printHighestLowestMark(marks);
        printCountMarks(marks);
        printHighestLowestStudent(marks);
    }

    public static void printTotalMarks(int[][] array) {

        for (int row = 0; row < array.length; row++) {
            int total = 0;
            for (int col = 0; col < array[row].length; col++) {
                total += array[row][col];
            }
            System.out.printf("Student %d Total : %d%n", row + 1, total );
        }
    }

    public static void printAverageMarks(int[][] array) {

        for (int row = 0; row < array.length; row++) {
            int total = 0;
            int subjectCount = 0;
            for (int col = 0; col < array[row].length; col++) {
                total += array[row][col];
                subjectCount++;
            }
            double average = (double) total / subjectCount;
            System.out.printf("Student %d Average : %.2f%n", row + 1, average );
        }
    }

    public static void printTotalSubjectMarks(int[][] array) {

        for (int col = 0; col < array[0].length; col++) {
            int total = 0;
            for (int row = 0; row < array.length; row++) {
                total += array[row][col];
            }
            System.out.printf("Subject %d Total : %d%n", col + 1, total );
        }
    }

    public static void printHighestLowestStudentMarks(int[][] array) {

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        for (int row = 0; row < array.length; row++) {
            int total = 0;
            for (int col = 0; col < array[row].length; col++) {
                total += array[row][col];
            }
            if (total > highest) {
                highest = total;
            }
            if (total < lowest) {
                lowest = total;
            }
//            System.out.printf("Student %d Total : %d%n", row + 1, total );
        }
        System.out.printf("Highest Total : %d%n", highest);
        System.out.printf("Lowest Total : %d%n", lowest);
    }

    public static void printHighestLowestSubjectMarks(int[][] array) {

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        for (int col = 0; col < array[0].length; col++) {
            int total = 0;
            for (int row = 0; row < array.length; row++) {
                total += array[row][col];
            }
            if (total > highest) {
                highest = total;
            }
            if (total < lowest) {
                lowest = total;
            }
//            System.out.printf("Subject %d Total : %d%n", col + 1, total );
        }
        System.out.printf("Highest Subject Total : %d%n", highest);
        System.out.printf("Lowest Subbject Total : %d%n", lowest);
    }

    public static void printHighestLowestMark(int[][] array) {
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                if(array[row][col] > highest){
                    highest = array[row][col];
                }

                if(array[row][col] < lowest){
                    lowest = array[row][col];
                }
            }
        }

        System.out.printf("Highest Mark : %d%n", highest);
        System.out.printf("Lowest Mark : %d%n", lowest);
    }

    public static void printCountMarks(int[][] array) {
        int higher90 = 0;
        int Between8089 = 0;
        int lower80 = 0;
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                if(array[row][col] >= 90){
                     higher90++;
                } else if(array[row][col] >= 80 && array[row][col] <= 89){
                    Between8089++;
                } else {
                    lower80++;
                }
            }
        }
        System.out.format("Number of marks greater than equals 90 = %d%n", higher90);
        System.out.format("Number of marks between 80 and 89 = %d%n", Between8089);
        System.out.format("Number of marks lower than 80 = %d%n", lower80);
    }

    public static void printHighestLowestStudent(int[][] array) {
        int topperStudent = 0;
        int weakestStudent = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        for (int row = 0; row < array.length; row++) {
            int total = 0;
            for (int col = 0; col < array[row].length; col++) {
                total += array[row][col];
            }
            if (total > highest) {
                highest = total;
                topperStudent = row + 1;
            }
            if (total < lowest) {
                lowest = total;
                weakestStudent = row + 1;
            }
        }

        System.out.println("Topper: Student " + topperStudent);
        System.out.println("Total: " + highest);
        System.out.println("Weakest Student : " + weakestStudent);
        System.out.println("Lowest: " + lowest);
    }
}
