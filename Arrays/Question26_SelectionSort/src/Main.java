import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] numbers = {29, 10, 14, 37, 13};
        int[] numbers2 = numbers.clone();

        selectionSort(numbers);
        selectionSortDescending(numbers2);

    }

    public static void selectionSort(int[] array) {

        int countComparisons = 0;
        int countSwaps = 0;

        for(int i= 0; i < array.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
                countComparisons++;

            }

            if (minIndex != i) {
                int temp = array[i];
                array[i] = array[minIndex];
                array[minIndex] = temp;

                countSwaps++;
            }
            System.out.printf("Pass %d%n", i + 1);
            System.out.println(Arrays.toString(array));
        }

        System.out.println("Sorted array : " + Arrays.toString(array));
        System.out.println("Count comparisons : " + countComparisons);
        System.out.println("Count swaps : " + countSwaps);
    }

    public static void selectionSortDescending(int[] array) {
        for(int i= 0; i < array.length - 1; i++) {
            int maxIndex = i;
            for(int j = i + 1; j < array.length; j++) {
                if(array[j] > array[maxIndex]) {
                    maxIndex = j;
                }
            }

            int temp = array[i];
            array[i] = array[maxIndex];
            array[maxIndex] = temp;
            System.out.printf("Pass %d%n" , i + 1);
            System.out.println(Arrays.toString(array));
        }
        System.out.println("Sorted array in descending : " + Arrays.toString(array));
    }
}
