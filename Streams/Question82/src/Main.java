import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] arr1 = {4, 2, 2, 8, 3, 3, 1};
        int[] arr2 = {5, 4, 3, 2, 1};
        int[] arr3 = {1, 2, 3, 4, 5};
        int[] arr4 = {1};
        int[] arr5 = {};
        int[] arr6 = {3, 3, 1, 2, 1};
        int[] arr7 = {-5, 10, -2, 7, -10, 3};
        int[] arr8 = {-5, -5, -2, 0, 2, 2};
        int[] arr9 = {0, 0, 0, 0};

        countingSort(arr1);
        countingSort(arr2);
        countingSort(arr3);
        countingSort(arr4);
        countingSort(arr5);
        countingSort(arr6);
        countingSort(arr7);
        countingSort(arr8);
        countingSort(arr9);

        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));
        System.out.println(Arrays.toString(arr3));
        System.out.println(Arrays.toString(arr4));
        System.out.println(Arrays.toString(arr5));
        System.out.println(Arrays.toString(arr6));
        System.out.println(Arrays.toString(arr7));
        System.out.println(Arrays.toString(arr8));
        System.out.println(Arrays.toString(arr9));
    }

    public static void countingSort(int[] arr) {

        if(arr == null || arr.length < 2) return;

        int max = arr[0];
        int min = arr[0];

        for(int num : arr) {

            max = Math.max(max, num);
            min = Math.min(min, num);
        }

        int range = max - min + 1;
        int[] count =  new int[range];

        for(int num : arr) {

            count[num - min]++;
        }

        int index = 0;
        for(int i = 0; i < range; i++) {

            while(count[i] > 0) {

                arr[index++] =  min + i;
                count[i]--;
            }
        }
    }
}
