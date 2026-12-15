import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] numbers = {64,34,25,12,22,11,90};
        int[] numbers2 = numbers.clone();
        int[] numbers3 = Arrays.copyOf(numbers, numbers.length);
        int[] numbers4 = new int[]{64,34,25,12,22,11,90};
        int[] numbers5 = Arrays.copyOfRange(numbers, 0 , numbers.length);
        int[] numbers6 = {5,4,3,2,1};
        int[] numbers7 = numbers6.clone();
        int[] numbers8 = Arrays.copyOf(numbers6, numbers6.length);

        System.out.println(Arrays.toString(numbers));
        System.out.println();
        bubbleSort(numbers);
        System.out.println();

        countComparisonsAndSwaps(numbers2);
        System.out.println();
        printArrayEveryPass(numbers3);
        System.out.println();
        descendingBubbleSort(numbers4);
        System.out.println();
        bubbleSort(numbers6);
        System.out.println();
        countComparisonsAndSwaps(numbers7);
    }

    public static void bubbleSort(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            boolean flag = false;
            for(int j = 0; j < array.length - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    flag = true;
                }
            }
            if (!flag) {
                System.out.println("Already Sorted.");
                System.out.println("Stopping Early.");
                break;
            }
        }
        System.out.println(Arrays.toString(array));
    }

    public static void countComparisonsAndSwaps(int[] array) {
        int countComparisons = 0;
        int countSwaps = 0;
        for (int i = 0; i < array.length - 1; i++) {
            boolean flag = false;
            for(int j = 0; j < array.length - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    countSwaps++;
                    flag = true;
                }
                countComparisons++;
            }
            if (!flag) {
                break;
            }
        }
        System.out.printf("Total Comparisons : %d%n" ,  countComparisons);
        System.out.printf("Total Swaps : %d%n" ,  countSwaps);
    }

    public static void printArrayEveryPass(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            boolean flag = false;
            for(int j = 0; j < array.length - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    flag = true;
                }
            }
            if (!flag) {
                break;
            }
            System.out.printf("Pass %d" , i + 1);
            System.out.println(Arrays.toString(array));
            System.out.println("_".repeat(30));
        }

    }
    public static void descendingBubbleSort(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            boolean flag = false;
            for(int j = 0; j < array.length - i - 1; j++) {
                if (array[j] < array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    flag = true;
                }
            }
            if (!flag) {
                System.out.println("Already Sorted.");
                System.out.println("Stopping Early.");
                break;
            }
        }
        System.out.println(Arrays.toString(array));
    }
}
