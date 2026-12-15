public class Main {

    public static void main(String[] args) {

        int[][][] school = {

                {
                        {80,85,90},
                        {70,75,80}
                },

                {
                        {88,92,95},
                        {60,65,70}
                }

        };

        printArray(school);
        System.out.println();
        printStudentMarks(school);
        System.out.println();
        printAverageMarksStudent(school);
        System.out.println();
        printHighestLowestMarks(school);
        System.out.println();
        printTotalMarksEveryClass(school);
        System.out.println();
        printBestClass(school);
        System.out.println();
        searchMarks(school,92);
        System.out.println();
        printSchoolAverage(school);
        System.out.println();
        printStudentsAverageAbove80(school);
        System.out.println();
        printTopperEachClass(school);
        System.out.println();
        printNumberOfStudentsAbove90(school);
        System.out.println();
        printHighestToLowestMarks(school);

    }

    public static void printArray(int[][][] arr) {

        for (int i = 0; i < arr.length; i++) {
            System.out.printf("Class %d%n" , i + 1);
            for (int j = 0; j < arr[i].length; j++) {
                System.out.printf("Student %d : " , j + 1);
                for (int k = 0; k < arr[i][j].length; k++) {
                    System.out.printf(" %d ", arr[i][j][k]);
                }
                System.out.println();
            }
            System.out.print("-".repeat(30));
            System.out.println();
        }
    }

    public static void printStudentMarks(int[][][] arr) {

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {
                int studentTotal = 0;
                for (int k = 0; k < arr[i][j].length; k++) {
                    studentTotal += arr[i][j][k];
                }
                System.out.printf("Class %d " , i + 1);
                System.out.printf("Student %d Total : %d%n" , j + 1 , studentTotal);
            }
            System.out.println();
        }
    }

    public static void printAverageMarksStudent(int[][][] arr) {

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {
                int studentTotal = 0;
                for (int k = 0; k < arr[i][j].length; k++) {
                    studentTotal += arr[i][j][k];
                }
                double averageMarks = (double) studentTotal / arr[i][j].length;
                System.out.printf("Class %d " , i + 1);
                System.out.printf("Student %d Total : %d%n" , j + 1 , studentTotal);
                System.out.printf("Student %d Average Marks : %.2f%n" , j + 1, averageMarks);
            }
            System.out.println();
        }
    }

    public static void printHighestLowestMarks(int[][][] array) {

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        int classHighest = 0;
        int classLowest = 0;
        int studentHighest = 0;
        int studentLowest = 0;

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                for (int k = 0; k < array[i][j].length; k++) {
                    if (array[i][j][k] > highest) {
                        highest = array[i][j][k];
                        classHighest = i;
                        studentHighest = j;
                    }

                    if (array[i][j][k] < lowest) {
                        lowest = array[i][j][k];
                        classLowest = i;
                        studentLowest = j;
                    }
                }
            }
        }

        System.out.printf("Highest Mark : %d%n" ,  highest);
        System.out.printf("Class : %d%n" ,  classHighest + 1);
        System.out.printf("Student : %d%n" ,  studentHighest + 1);
        System.out.printf("Lowest Mark : %d%n",  lowest);
        System.out.format("Class : %d%n" ,  classLowest + 1);
        System.out.printf("Student : %d%n" ,  studentLowest + 1);
    }

    public static void printTotalMarksEveryClass(int[][][] array) {
        for (int i = 0; i < array.length; i++) {
            int totalMarks = 0;
            for (int j = 0; j < array[i].length; j++) {
                for (int k = 0; k < array[i][j].length; k++) {
                    totalMarks += array[i][j][k];
                }
            }
            System.out.printf("Class %d Total : %d%n" , i + 1, totalMarks);
        }
    }

    public static void printBestClass(int[][][] array) {
        int bestClassMarks = Integer.MIN_VALUE;
        int bestClass = 0;
        for (int i = 0; i < array.length; i++) {
            int totalMarks = 0;
            for (int j = 0; j < array[i].length; j++) {
                for (int k = 0; k < array[i][j].length; k++) {
                    totalMarks += array[i][j][k];
                }
            }
            if (totalMarks > bestClassMarks) {
                bestClassMarks = totalMarks;
                bestClass = i;
            }
        }
        System.out.format("Best Class : %d%n" , bestClass + 1);
        System.out.format("Best Class Marks : %d%n", bestClassMarks);
    }

    public static void searchMarks(int[][][] array , int target) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                for (int k = 0; k < array[i][j].length; k++) {
                    if (array[i][j][k] == target) {
                        System.out.format("Found%n");
                        System.out.printf("Class : %d%n" , i + 1);
                        System.out.printf("Student : %d%n" , j + 1);
                        System.out.printf("Mark Position : %d%n" , k + 1);
                        return;
                    }
                }
            }
        }
    }

    public static void printSchoolAverage(int[][][] array) {

        int totalMarks = 0;
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                for (int k = 0; k < array[i][j].length; k++) {
                    totalMarks += array[i][j][k];
                    count++;
                }
            }
        }

        double averageMarks = (double) totalMarks / count;
        System.out.format("Average Marks Of School : %.2f%n", averageMarks);
    }

    public static void printStudentsAverageAbove80(int[][][] array) {

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                int studentTotal = 0;
                for (int k = 0; k < array[i][j].length; k++) {
                    studentTotal += array[i][j][k];
                }
                double averageMarks = (double) studentTotal / array[i][j].length;

                if(averageMarks >= 80) {
                    System.out.format("Class %d " , i + 1);
                    System.out.format("Student %d Average : %.2f%n" , j + 1, averageMarks);
                }
            }
        }
    }

    public static void printTopperEachClass(int[][][] array) {
        for (int i = 0; i < array.length; i++) {
            int highest = Integer.MIN_VALUE;
            int StudentNumber = 0;
            for (int j = 0; j < array[i].length; j++) {
                int studentTotal = 0;
                for (int k = 0; k < array[i][j].length; k++) {

                    studentTotal += array[i][j][k];
                }
                if (studentTotal > highest) {
                    highest = studentTotal;
                    StudentNumber = j;
                }
            }
            System.out.format("Topper Of Class %d%n" , i + 1);
            System.out.format("Student Number : %d%n" , StudentNumber + 1);
            System.out.printf("Student Marks : %d%n" , highest);
        }
    }

    public static void printNumberOfStudentsAbove90(int[][][] array) {

        int count = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                boolean flag = false;
                for (int k = 0; k < array[i][j].length; k++) {
                    if (array[i][j][k] >= 90) {
                        flag = true;
                    }
                }

                if (flag) {
                    count++;
                }
            }
        }
        System.out.format("Number of Students Above 90 : %d%n", count);
    }

    public static void printHighestToLowestMarks(int[][][] school) {

        int class1Total = 0;
        int class2Total = 0;

        for (int student = 0; student < school[0].length; student++) {
            for (int mark = 0; mark < school[0][student].length; mark++) {
                class1Total += school[0][student][mark];
            }
        }

        for (int student = 0; student < school[1].length; student++) {
            for (int mark = 0; mark < school[1][student].length; mark++) {
                class2Total += school[1][student][mark];
            }
        }

        if (class1Total >= class2Total) {

            System.out.println("Rank 1 : Class 1 Total = " + class1Total);
            System.out.println("Rank 2 : Class 2 Total = " + class2Total);

        } else {

            System.out.println("Rank 1 : Class 2 Total = " + class2Total);
            System.out.println("Rank 2 : Class 1 Total = " + class1Total);

        }
    }
}
