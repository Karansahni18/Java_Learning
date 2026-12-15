import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 10, 30, 20, 10, 40, 30};

        int uniqueCount = 0;
        int duplicateCount = 0;

        // ----------------------------
        // Task 1 : Print Unique Elements
        // ----------------------------
        System.out.println("Unique Elements:");

        for (int i = 0; i < numbers.length; i++) {

            boolean alreadyPrinted = false;

            // Check LEFT side
            for (int j = 0; j < i; j++) {

                if (numbers[i] == numbers[j]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (alreadyPrinted) {
                continue;
            }

            System.out.println(numbers[i]);
            uniqueCount++;
        }

        System.out.println("\nTotal Unique Elements : " + uniqueCount);

        // ----------------------------
        // Task 2 & 3 : Print Duplicate Elements
        // ----------------------------
        System.out.println("\nDuplicate Elements:");

        for (int i = 0; i < numbers.length; i++) {

            boolean alreadyPrinted = false;

            // Check LEFT side
            for (int j = 0; j < i; j++) {

                if (numbers[i] == numbers[j]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (alreadyPrinted) {
                continue;
            }

            boolean duplicate = false;

            // Check RIGHT side
            for (int j = i + 1; j < numbers.length; j++) {

                if (numbers[i] == numbers[j]) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                System.out.println(numbers[i]);
                duplicateCount++;
            }
        }

        System.out.println("\nTotal Duplicate Values : " + duplicateCount);

        // ----------------------------
        // Bonus Challenge
        // Create Array of Unique Values
        // ----------------------------

        int[] uniqueArray = new int[uniqueCount];
        int index = 0;

        for (int i = 0; i < numbers.length; i++) {

            boolean alreadyPrinted = false;

            for (int j = 0; j < i; j++) {

                if (numbers[i] == numbers[j]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (alreadyPrinted) {
                continue;
            }

            uniqueArray[index] = numbers[i];
            index++;
        }

        System.out.println("\nOriginal Array : " + Arrays.toString(numbers));
        System.out.println("Unique Array   : " + Arrays.toString(uniqueArray));
    }
}