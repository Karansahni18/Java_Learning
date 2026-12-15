public class Main {

    public static void main(String[] args) {

         int[] numbers = {3, 7, 10, 15, 18, 25, 30, 41, 56};

        System.out.println("Found at index " + binarySearch(numbers,25));
        System.out.println("Found at index " + binarySearch(numbers,3));
        System.out.println("Found at index " + binarySearch(numbers,56));
        int index = binarySearch(numbers,100);

        if (index != -1) {
            System.out.println("Found at index " + index);
        } else {
            System.out.println("Not Found");
        }
        printBinarySearch(numbers,25);
    }

    public static int binarySearch(int[] array , int target) {

        int low = 0;
        int high = array.length - 1;

        while(low <= high) {

            int mid = low + (high - low)/2;

            if(array[mid] == target) {
                return mid;
            } else if(array[mid] < target) {
                low = mid + 1;
            } else if(array[mid] > target) {
                high = mid - 1;
            }
        }

        return -1;
    }

    public static int printBinarySearch(int[] array , int target) {

        int low = 0;
        int high = array.length - 1;
        int countComparisons = 0;


        while(low <= high) {

            int mid = low + (high - low)/2;

            System.out.printf("First Index= %d%n" , low);
            System.out.printf("Last Index = %d%n" , high);
            System.out.printf("Middle Index = %d%n", mid);
            System.out.printf("Middle Value = %d%n", array[mid]);
            countComparisons++;
            if(array[mid] == target) {
                System.out.printf("Count Comparisons = %d%n" , countComparisons);
                return mid;
            } else if(array[mid] < target) {
                low = mid + 1;
            } else if(array[mid] > target) {
                high = mid - 1;
            }


        }

        return -1;
    }
}
