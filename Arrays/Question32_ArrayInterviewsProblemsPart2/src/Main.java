import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] numbers1 = {1, 2, 3, 4, 5};

        reverseArray(numbers1);
        System.out.println(Arrays.toString(numbers1));

        int[] numbers2 = {4, 7, 2, 9, 10, 15};
        countEvenOdd(numbers2);

        int[] numbers3 = {-5, 0, 12, -8, 7, 0};
        countPositiveNegativeAndZero(numbers3);

        int[] numbers4 = {0, 1, 0, 3, 12};
        moveZeroes(numbers4);
        System.out.println(Arrays.toString(numbers4));

        int[] numbers5 = {1,2,3};
        int[] numbers6 = {1,2,3};
        int[] numbers7 = {3,2,1};

        System.out.println(checkEqualArrays(numbers5, numbers6));
        System.out.println(checkEqualArrays(numbers6, numbers7));

        int[] numbers8 = {1,2,3 ,4,5};
        rightRotate(numbers8);
        System.out.println(Arrays.toString(numbers8));

        int[] numbers9 = {10,20,30,40};
        int[] numbers10 = {5,5,5};
        int[] numbers11 = {5,5,5,4};
        int[] numbers12 = {5,5,5,4,3};

        System.out.println(printThirdLargest(numbers9));
        System.out.println(printThirdLargest(numbers10));
        System.out.println(printThirdLargest(numbers11));
        System.out.println(printThirdLargest(numbers12));
    }

    public static void reverseArray(int[] array) {

        for(int i = 0; i < array.length / 2; i++) {
            int temp = array[i];
            array[i] = array[array.length - i - 1];
            array[array.length - i - 1] = temp;
        }
    }

    public static void countEvenOdd(int[] array) {

        int evenCount = 0;
        int oddCount = 0;

        for(int numbers : array) {
            if(numbers % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.printf("Even Numbers : %d%n" , evenCount);
        System.out.printf("Odd Numbers : %d%n" , oddCount);
    }

    public static void countPositiveNegativeAndZero(int[] array) {
        int positiveCount = 0;
        int negativeCount = 0;
        int zeroCount = 0;

        for(int numbers : array) {
            if(numbers < 0) {
                negativeCount++;
            } else if(numbers > 0){
                positiveCount++;
            } else {
                zeroCount++;
            }
        }

        System.out.printf("Positive : %d%n" , positiveCount);
        System.out.printf("Negative : %d%n" , negativeCount);
        System.out.printf("Zero : %d%n" , zeroCount);
    }

    public static void moveZeroes(int[] array) {
        int insertIndex = 0;
        for(int i = 0; i < array.length; i++) {

            if(array[i] != 0) {
                array[insertIndex++] = array[i];
            }
        }

        while(insertIndex < array.length) {
            array[insertIndex++] = 0;
        }
    }

    public static boolean checkEqualArrays(int[] array1, int[] array2){

        if(array1.length != array2.length) return false;

        for(int i = 0; i < array1.length; i++) {
            if(array1[i] != array2[i]) return false;
        }
        return true;
    }

    public static void rightRotate (int[] array) {

        int last = array[array.length - 1];

        for(int i = array.length - 1; i > 0; i--) {
            array[i] = array[i - 1];
        }
        array[0] = last;
    }

    public static int printThirdLargest(int[] array) {

        int largest = array[0];
        int secondLargest = Integer.MIN_VALUE;
        int thirdLargest = Integer.MIN_VALUE;

        if(array.length < 3) return -1;

        boolean hasSecondLargest = false;
        boolean hasThirdLargest = false;

        for(int i = 1; i < array.length; i++) {

            if(array[i] > largest) {
                if (hasSecondLargest) {
                    thirdLargest = secondLargest;
                    hasThirdLargest = true;
                }

                secondLargest = largest;
                hasSecondLargest = true;
            } else if(array[i] < largest && (!hasSecondLargest || array[i] > secondLargest)) {
                if (hasSecondLargest) {
                    thirdLargest = secondLargest;
                    hasThirdLargest = true;
                }

                secondLargest = array[i];
                hasSecondLargest = true;
            } else if(hasSecondLargest && array[i] < secondLargest && (!hasThirdLargest || array[i] > thirdLargest)) {
                thirdLargest = array[i];
                hasThirdLargest = true;
            }
        }

        return hasThirdLargest ? thirdLargest : -1;
    }
}
