import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] array1 = {10,20,30,40,50};

        int[] array2 = {10,20,30,40,50};

        int[] array3 = array1;

        System.out.println(array1 == array2);
        System.out.println(array1 == array3);
        System.out.println(Arrays.equals(array1,array2));

        int[] test1 = {1,2,3};

        int[] test2 = {1,2,3};

        int[] test3 = {1,2,4};

        int[] test4 = {1,2};
        System.out.println(areEqual(test1,test2));
        System.out.println(areEqual(test1,test3));
        System.out.println(areEqual(test1,test4));
    }

    public static boolean areEqual(int[] a, int[] b) {

        boolean result = true;
        if(a.length != b.length){
            return false;
        }

        for(int i = 0; i < a.length; i++) {
            if(a[i] != b[i]) {
                return false;
            }
        }

        return result;
    }
}
