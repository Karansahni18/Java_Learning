import java.util.Arrays;

public class Main {

    static void change(int value, int[] a, int[] b) {
        value += 5;

        a[0] += 10;

        a = new int[]{100, 200};

        b[1] += 20;

        b = a;
        b[0] += 1;
    }

    public static void main(String[] args) {
        int value = 7;

        int[] data = {1, 2};
        int[] alias = data;

        change(value, data, alias);

        System.out.println(value);
        System.out.println(Arrays.toString(data));
        System.out.println(Arrays.toString(alias));
        System.out.println(data == alias);
    }
}