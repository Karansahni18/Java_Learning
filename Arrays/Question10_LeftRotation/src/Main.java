import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        // Task 1
        System.out.println("Original Array:");
        System.out.println(Arrays.toString(numbers));

        // Task 2
        leftRotate(numbers);
        System.out.println("\nAfter 1 Left Rotation:");
        System.out.println(Arrays.toString(numbers));

        // Reset array
        numbers = new int[]{10, 20, 30, 40, 50};

        // Task 3
        leftRotate(numbers);
        leftRotate(numbers);
        leftRotate(numbers);

        System.out.println("\nAfter 3 Left Rotations:");
        System.out.println(Arrays.toString(numbers));

        // Reset array
        numbers = new int[]{10, 20, 30, 40, 50};

        // Bonus
        leftRotate(numbers, 17);

        System.out.println("\nAfter 17 Left Rotations:");
        System.out.println(Arrays.toString(numbers));
    }

    // One Left Rotation
    public static void leftRotate(int[] array) {

        int first = array[0];

        for (int i = 0; i < array.length - 1; i++) {
            array[i] = array[i + 1];
        }

        array[array.length - 1] = first;
    }

    // K Left Rotations
    public static void leftRotate(int[] array, int k) {

        k = k % array.length;

        for (int rotation = 0; rotation < k; rotation++) {
            leftRotate(array);
        }
    }
}