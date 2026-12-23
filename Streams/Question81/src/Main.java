import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] arr1 = {5, 1, 4, 2, 8};
        int[] arr2 = {5, 4, 3, 2, 1};
        int[] arr3 = {1, 2, 3, 4, 5};
        int[] arr4 = {1};
        int[] arr5 = {};
        int[] arr6 = {3, 3, 1, 2, 1};
        int[] arr7 = {2, 5, 7, 10, 6};
        int[] arr8 = {-5, 10, -2, 7, -10, 3};

        quickSort(arr1);
        quickSort(arr2);
        quickSort(arr3);
        quickSort(arr4);
        quickSort(arr5);
        quickSort(arr6);
        quickSort(arr7);
        quickSort(arr8);

        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));
        System.out.println(Arrays.toString(arr3));
        System.out.println(Arrays.toString(arr4));
        System.out.println(Arrays.toString(arr5));
        System.out.println(Arrays.toString(arr6));
        System.out.println(Arrays.toString(arr7));
        System.out.println(Arrays.toString(arr8));
    }

    public static void quickSort(int[] arr) {

        if(arr == null || arr.length < 2) return;

        quickSort(arr, 0 , arr.length - 1);
    }

    public static void quickSort(int[] arr, int left , int right) {

        if(left >= right) return;

        int pivotIndex = hoarePartition(arr, left, right);

        quickSort(arr, left , pivotIndex);
        quickSort(arr, pivotIndex + 1, right);
    }

    public static int hoarePartition(int[] arr, int left, int right) {

        int pivot = arr[left + (right - left) / 2];

        int i = left - 1;
        int j = right + 1;

        while(true) {

            do {
                i++;
            }while(arr[i] < pivot);

            do {
                j--;
            }while(arr[j] > pivot);

            if(i >= j) return j;

            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
}
