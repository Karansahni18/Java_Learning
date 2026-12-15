public class Main {

    public static void main(String[] args) {

        int[] array1 = {5, 8, 2, 9, 1};

        int[] array2 = {10, 20, 30, 40, 50};

        int[] array3 = {7};

        int[] array4 = {4, 4, 4, 4};

        int[] array5 = {1, 3, 5, 7, 9};

        System.out.println(findLargest(array1));
        System.out.println(findLargest(array2));
        System.out.println(findLargest(array3));
        System.out.println(findLargest(array4));
        System.out.println(findLargest(array5));
        System.out.println();
        System.out.println(findSecondLargest(array1));
        System.out.println(findSecondLargest(array2));
        System.out.println(findSecondLargest(array3));
        System.out.println(findSecondLargest(array4));
        System.out.println(findSecondLargest(array5));
        System.out.println();
        System.out.println(findSmallest(array1));
        System.out.println(findSmallest(array2));
        System.out.println(findSmallest(array3));
        System.out.println(findSmallest(array4));
        System.out.println(findSmallest(array5));
        System.out.println();
        System.out.println(isSortedAscending(array1));
        System.out.println(isSortedAscending(array2));
        System.out.println(isSortedAscending(array3));
        System.out.println(isSortedAscending(array4));
        System.out.println(isSortedAscending(array5));
        System.out.println();
        System.out.println(findAverage(array1));
        System.out.println(findAverage(array2));
        System.out.println(findAverage(array3));
        System.out.println(findAverage(array4));
        System.out.println(findAverage(array5));
        System.out.println();
        printMaximumMinimum(array1);
        printMaximumMinimum(array2);
        printMaximumMinimum(array3);
        printMaximumMinimum(array4);
        printMaximumMinimum(array5);
    }

    public static int findLargest(int[] array) {

        int largest = array[0];

        for(int i = 1; i < array.length; i++) {
            if(array[i] > largest) {
                largest = array[i];
            }
        }

        return largest;
    }

    public static int findSecondLargest(int[] array) {

        int largest = array[0];
        int secondLargest = Integer.MIN_VALUE;

        if(array.length < 2) {
            return -1;
        }

        boolean foundSecondLargest = false;
        for(int i = 1; i < array.length; i++) {

            if(array[i] > largest) {
                secondLargest = largest;
                largest = array[i];
                foundSecondLargest = true;
            } else if(array[i] > secondLargest && array[i] < largest) {
                secondLargest = array[i];
                foundSecondLargest = true;
            }
        }

        if(!foundSecondLargest){
            return -1;
        }

        return secondLargest;
    }

    public static int findSmallest(int[] array) {

        int smallest = array[0];

        for(int i = 1; i < array.length; i++) {
            if(array[i] < smallest) {
                smallest = array[i];
            }
        }

        return smallest;
    }

    public static boolean isSortedAscending(int[] array) {

        for(int i = 0; i < array.length - 1; i++) {
            if(array[i] > array[i + 1]) {
                return false;
            }
        }

        return true;
    }

    public static double findAverage(int[] array) {
        int sum = 0;
        for (int i : array) {
            sum += i;
        }

        return (double) sum / array.length;
    }

    public static void printMaximumMinimum(int[] array) {
        int minimum = array[0];
        int maximum = array[0];

        for(int i : array) {
            if(i < minimum) {
                minimum = i;
            }
            if(i > maximum) {
                maximum = i;
            }
        }

        System.out.printf("Maximum Value : %d%n" , maximum);
        System.out.printf("Minimum Value : %d%n" , minimum);
    }
}
