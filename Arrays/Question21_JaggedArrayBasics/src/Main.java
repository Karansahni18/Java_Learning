import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[][] numbers = {
                {10,20},
                {30,40,50,60},
                {70},
                {80,90,100}
        };

        printJaggedArray(numbers);
        printRowLength(numbers);
        printTotalElements(numbers);
        printLargestSmallestRow(numbers);
        printReversedArray(numbers);
        printReversedRow(numbers);
        printRowAverage(numbers);
        printLongestShortestRow(numbers);


        int[][] numbers2 = new int[4][0];

        numbers2[0] = new int[2];
        numbers2[1] = new int[4];
        numbers2[2] = new int[1];
        numbers2[3] = new int[3];


        int sum = 0;
        for(int i = 0; i < numbers2.length; i ++) {
            for(int j = 0; j < numbers2[i].length; j++) {
                sum += 10;
                numbers2[i][j] += sum;
            }
        }

        System.out.println(Arrays.deepToString(numbers2));
    }

    public static void printJaggedArray(int[][] array) {

        for (int i = 0; i < array.length; i++) {
            for(int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void printRowLength(int[][] array) {

        for(int i = 0; i < array.length; i++) {

            int count = 0;
            for(int j = 0; j < array[i].length; j++) {

                count++;
            }
            System.out.format("Row %d Length : %d%n" , i + 1 , count);
        }
    }

    public static void printTotalElements(int[][] array) {

        int count = 0;
        for (int[] ints : array) {
            for (int j = 0; j < ints.length; j++) {

                count++;
            }
        }

        System.out.printf("Total Elements : %d%n" , count);
    }

    public static void printLargestSmallestRow(int[][] array) {

        int largestRow = 0;
        int smallestRow = 0;
        int largestLength = array[0].length;
        int smallestLength = array[0].length;
        for(int i = 0; i < array.length; i++) {
            int count = 0;
            for(int j = 0; j < array[i].length; j++) {
                count++;
            }
            if(count > largestLength) {
                largestLength = count;
                largestRow = i + 1;
            }
            if(count < smallestLength) {
                smallestLength = count;
                smallestRow = i + 1;
            }
        }

        System.out.format("Largest Row : %d%n" , largestRow);
        System.out.format("Largest Row Length : %d%n", largestLength);
        System.out.format("Smallest Row : %d%n", smallestRow);
        System.out.format("Smallest Row Length : %d%n", smallestLength);
    }

    public static void printReversedArray(int[][] array) {

        for(int i = array.length - 1; i >= 0; i--) {
            for(int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void printReversedRow(int[][] array) {

        for (int i  = 0; i < array.length; i++) {
            for (int j = array[i].length - 1; j >= 0; j--) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void printRowAverage(int[][] array) {

        int rowIndex = 1;
        for(int[] row : array) {
            int sum = 0;
            int count = 0;
            for(int column : row) {
                sum += column;
                count++;
            }
            double average = (double) sum/count;
            System.out.format("Row %d average : %.2f%n" , rowIndex , average );
            rowIndex++;
        }
    }

    public static void printLongestShortestRow(int[][] array) {

        int longestRow = 0;
        int longestLength = array[0].length;
        int smallestRow = 0;
        int smallestLength = array[0].length;

        for(int i = 0; i < array.length; i++) {
            int count = 0;
            for(int j = 0; j < array[i].length; j++) {
                count++;
            }

            if(count > longestLength) {
                longestLength = count;
                longestRow = i;
            }
            if(count < smallestLength) {
                smallestLength = count;
                smallestRow = i;
            }
        }

        System.out.println("Longest Row : " + Arrays.toString(array[longestRow]));
        System.out.println("Smallest Row : " + Arrays.toString(array[smallestRow]));
    }
}
