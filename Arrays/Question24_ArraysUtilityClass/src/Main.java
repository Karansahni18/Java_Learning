import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] numbers = {40,10,70,20,90,30};

        String s = Arrays.toString(numbers);
        System.out.println(s);
        Arrays.sort(numbers);
        System.out.println(Arrays.toString(numbers));

        int a = Arrays.binarySearch(numbers, 70);
        System.out.println(a);

        int[] copyArray = Arrays.copyOf(numbers , numbers.length);
        System.out.println(Arrays.toString(numbers));
        System.out.println(Arrays.toString(copyArray));
        copyArray[0] = 999;
        System.out.println(Arrays.toString(numbers));
        System.out.println(Arrays.toString(copyArray));

        int[] newArray = new int[5];
        Arrays.fill(newArray , 5);
        System.out.println(Arrays.toString(newArray));

        int[] b = {1,2,3};

        int[] c = {1,2,3};

        System.out.println(Arrays.equals(b , c));
        int[] d = {1,2,4};
        System.out.println(Arrays.compare(c , d));

        int [] numbers2 ={40,10,70,20,90,30};
        printArrayInfo(numbers2);

        reverseCopy(numbers2);

        int [] numbers3 ={40,10,70,20,90,30};
        System.out.println(isSorted(numbers2));
        System.out.println(isSorted(numbers3));

        copyRange(numbers3,1,4);

        int[] numbers4 = Arrays.copyOf(numbers3,numbers3.length);
        numbers4[0] = 999;
        System.out.println(Arrays.toString(numbers3));
        System.out.println(Arrays.toString(numbers4));
    }

    public static void printArrayInfo(int[] array) {

        System.out.println(array.length);

        System.out.println("First Element : " + array[0]);
        System.out.println("Last Element : " + array[array.length-1]);
        int max = array[0];
        int min = array[0];

        for(int i=1;i<array.length;i++){

            if(array[i]>max)
                max=array[i];

            if(array[i]<min)
                min=array[i];

        }
        System.out.println("Maximum : " + max);
        System.out.println("Minimum : " + min);
    }

    public static void reverseCopy(int[] array) {


        int[] reversedArray = new int[array.length];int temp;

        for(int i = 0; i < array.length; i++){
            reversedArray[i] = array[array.length-1-i];
        }
        System.out.println("Original Array : " + Arrays.toString(array));
        System.out.println("Reversed Array : " + Arrays.toString(reversedArray));
    }

    public static boolean isSorted(int[] array) {

        for(int i = 0; i < array.length - 1; i++) {
            if (array[i] > array[i+1]) {
                return false;
            }
        }

        return true;
    }

    public static void copyRange(int[] array, int start , int end) {

        int[] array2 = Arrays.copyOfRange(array,start,end);

        System.out.println(Arrays.toString(array2));
    }
}
