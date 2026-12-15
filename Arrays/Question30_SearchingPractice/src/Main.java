public class Main {

    public static void main(String[] args) {
        int[] sortedNumbers = {3, 7, 10, 15, 18, 25, 30, 41, 56};

        int[] unsortedNumbers = {29, 10, 14, 37, 13, 25, 8};

        System.out.println(linearSearch(unsortedNumbers, 37));
        System.out.println(binarySearch(sortedNumbers, 30));

        System.out.println(linearSearch(unsortedNumbers, 100));
        System.out.println(binarySearch(sortedNumbers, 100));

        search(unsortedNumbers,100,false);
        search(sortedNumbers,100,true);

    }

    public static int linearSearch(int[] array , int target) {

        for(int i = 0; i < array.length; i++) {
            if(array[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public static int binarySearch(int[] array , int target) {

        int low = 0;
        int high = array.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (array[mid] == target) {
                return mid;
            } else if (array[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }

    public static void search(int[] array, int target, boolean isSorted) {

        System.out.println("Algorithm Used:");
        if(isSorted) {
            System.out.println("Binary Search");
            System.out.println(binarySearch(array, target));
        } else  {
            System.out.println("Linear Search");
            System.out.println(linearSearch(array, target));
        }
    }
}
