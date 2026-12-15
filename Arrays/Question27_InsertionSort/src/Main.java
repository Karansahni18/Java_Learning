import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] numbers = {29,10,14,37,13};
        int[] numbers2 = numbers.clone();

        insertionSort(numbers);
        System.out.println();
        insertionSortDescending(numbers2);
    }

    public static void insertionSort(int[] array) {


        int countComparisons = 0;
        int countShift = 0;

        for(int i = 1; i < array.length; i++) {

            int key = array[i];
            int j = i - 1;
            while(j >= 0 ) {
                countComparisons++;

                if (array[j] > key) {
                    array[j + 1] = array[j];
                    countShift++;
                    j--;
                } else {
                    break;
                }
            }
            if (j + 1 != i) {
                array[j + 1] = key;
            }
            System.out.printf("Pass %d%n" , i);
            System.out.println(Arrays.toString(array));
        }
        System.out.println("Sorted Array : " + Arrays.toString(array));
        System.out.printf("Count Comparisons : %d%n", countComparisons);
        System.out.printf("Count Shift : %d%n", countShift);
    }

    public static void insertionSortDescending(int[] array) {

        for(int i = 1; i < array.length; i++) {

            int key = array[i];
            int j = i - 1;
            while(j >= 0 && array[j] < key) {
                array[j + 1] = array[j];
                j--;

            }
            array[j + 1] = key;
            System.out.printf("Pass %d%n" , i);
            System.out.println(Arrays.toString(array));

        }

    }
}
