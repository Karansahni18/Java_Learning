import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] numbers1 = {1,2,2,3,4,4,5};
        removeDuplicates(numbers1);

        System.out.println();
        int[] numbers2 = {1,2,2,3,1,4,2};
        countFrequency(numbers2);

        int[] numbers3 = {1,2,4,5};
        int[] numbers4 = {2,3,4,5};
        int[] numbers5 = {3,1,2,5};

        int a = findMissingNumber(numbers3);
        int b = findMissingNumber(numbers4);
        int c = findMissingNumber(numbers5);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        int d = findMissingNumber2(numbers3);
        int e = findMissingNumber2(numbers4);
        int f = findMissingNumber2(numbers5);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);

        int[] numbers6 = {1,2,3};
        int[] numbers7 = {4,5,6};
        int[] mergeArray = mergeArrays(numbers6, numbers7);
        System.out.println(Arrays.toString(mergeArray));

        int[] numbers8 = {1,2,3,4};
        int[] numbers9 = {3,4,5,6};
        printCommonElements(numbers8, numbers9);

        int[] numbers10 = {1,2,3,2,1};
        System.out.println(checkPalindromeArray(numbers10));
        System.out.println(checkPalindromeArray(numbers8));

        int[] numbers11 = {16, 17, 4, 3, 5, 2};
        int[] numbers12 = {7, 4, 5, 7, 3};
        printLeaders(numbers11);
        printLeaders(numbers12);

        int[] numbers13 = {100,4,200,1,3,2};
        System.out.println(longestConsecutiveSequence(numbers13));

        int[] numbers14 = {2,7,11,15};
        int[] numbers15 = twoSum(numbers14,9);
        System.out.println(Arrays.toString(numbers15));
    }

    public static void removeDuplicates(int[] array) {

        for(int i = 0; i < array.length; i++){
            boolean hasDuplicate = false;
            for(int j = i + 1; j < array.length; j++){
                if (array[i] == array[j]) {
                    hasDuplicate = true;
                    break;
                }
            }
            if(!hasDuplicate){
                System.out.print(array[i] + " ");
            }
        }
    }

    public static void countFrequency(int[] array) {

        for(int i = 0; i < array.length; i++){

            boolean hasCounted = false;

            for(int j = 0; j < i; j++) {
                if (array[i] == array[j]) {
                    hasCounted = true;
                    break;
                }
            }
            if(hasCounted) {
                continue;
            }
            int count = 0;
            for(int j = 0; j < array.length; j++) {
                if (array[i] == array[j]) {
                    count++;
                }
            }

            System.out.printf("%d -> %d%n" , array[i], count);

        }
    }

    public static int findMissingNumber(int[] array) {


        for(int i = 1; i <= array.length + 1; i++) {
            boolean found = false;
            for(int j = 0; j < array.length; j++) {
                if(array[j] == i) {
                    found = true;
                    break;
                }
            }
            if(!found) {
                return i;
            }
        }

        return -1;
    }

    public static int findMissingNumber2(int[] array) {

        int n = array.length + 1;
        int expectedSum = ((n) * (n + 1)) / 2;
        int actualSum = 0;

        for (int number : array) {
            actualSum += number;
        }

        return (expectedSum - actualSum);
    }

    public static int[] mergeArrays(int[] array1, int[] array2) {

        int n = array1.length + array2.length;
        int[] result = new int[n];
        result = Arrays.copyOf(array1, n);

        for(int i = 0; i < array2.length; i++) {
            result[array1.length + i] = array2[i];
        }



        return result;
    }

    public static void printCommonElements(int[] array1, int[] array2) {

        for(int i = 0; i < array1.length; i++) {
            for(int j = 0; j < array2.length; j++) {
                if(array1[i] == array2[j]) {
                    System.out.println(array1[i]);
                    break;
                }
            }
        }
    }

    public static boolean checkPalindromeArray(int[] array) {

        for(int i = 0; i < array.length/2; i++) {
            if(array[i] != array[array.length - i - 1]) {
                return false;
            }
        }

        return true;
    }

    public static void printLeaders(int[] array) {

        for (int i = 0; i < array.length; i++) {
            boolean flag = true;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] > array[i]) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                System.out.println(array[i]);
            }
        }
    }

    public static int longestConsecutiveSequence(int[] array) {
        int maxLength = 0;

        for(int i = 0; i < array.length; i++) {
            int current =  array[i];
            int length = 1;
            boolean found = true;
            while(found) {
                found = false;
                for(int j = 0; j < array.length; j++) {
                    if(array[j] == current + 1) {
                        found = true;
                        current++;
                        length++;
                        break;
                    }
                }
            }
            if(length > maxLength) {
                maxLength = length;
            }
        }

        return maxLength;
    }

    public static int[] twoSum(int[] array, int target) {

        for(int i = 0; i < array.length; i++) {
            for(int j = i + 1; j < array.length; j++) {
                if(array[i] + array[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[] { -1,-1};
    }
}
