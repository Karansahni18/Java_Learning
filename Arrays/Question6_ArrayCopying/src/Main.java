import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] original = {10,20,30,40,50};

        int[] copy = original;

        copy[0] = 100;

        System.out.println(Arrays.toString(original));
        System.out.println(Arrays.toString(copy));

        original = new int[]{10, 20, 30, 40, 50};

        int[] copy2 = new int[original.length];
        for(int i = 0; i < original.length; i++) {
            copy2[i] = original[i];
        }
        copy2[1] = 500;

        System.out.println(Arrays.toString(original));
        System.out.println(Arrays.toString(copy2));

        int[] copy3 = Arrays.copyOf(original, original.length);
        copy3[1] = 300;
        System.out.println(Arrays.toString(original));
        System.out.println(Arrays.toString(copy3));

        int[] copy4 = original.clone();
        copy4[1] = 800;
        System.out.println(Arrays.toString(original));
        System.out.println(Arrays.toString(copy4));

        System.out.println("Sum of original : " + arraySum(original));
        System.out.println("Sum of copy3 : " + arraySum(copy3));

        int[] copy5 = copyArray(original);
        copy5[1] = 1000;
        System.out.println(Arrays.toString(original));
        System.out.println(Arrays.toString(copy5));
    }

    public static int arraySum(int[] array) {
        int sum = 0;
        for(int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        return sum;
    }

    public static int[] copyArray(int[] orginal) {
        int[] copy = new int[orginal.length];
        for(int i = 0; i < orginal.length; i++) {
            copy[i] = orginal[i];
        }
        return copy;
    }
}
