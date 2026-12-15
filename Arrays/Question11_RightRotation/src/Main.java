import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] numbers = {10,20,30,40,50};

        System.out.println(Arrays.toString(numbers));

        rightRotate(numbers);
        System.out.println(Arrays.toString(numbers));

        numbers = new int[] {10,20,30,40,50};

        rightRotate(numbers,3);
        System.out.println(Arrays.toString(numbers));

    }

    public static void rightRotate(int[] array) {
        int last = array[array.length - 1];

        for(int i = array.length - 1; i > 0; i--) {
            array[i] = array[i - 1];
        }

        array[0] = last;
    }

    public static void rightRotate(int[] array, int k) {
        k = k % array.length;

        for(int i = 0; i < k; i++) {

            rightRotate(array);
        }
    }
}
