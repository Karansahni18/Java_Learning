import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] marks = {78,85,92,75,88,92,67};

        int target = 92;
        int count = 0;
        boolean found = false;
        int search = 100;

        for(int i = 0; i < marks.length; i++){
            System.out.println("Student " + (i + 1) + " : " + marks[i]);
            if(marks[i] == target) {
                System.out.printf("%d found at index %d%n" , target , i);
                count++;
                marks[i] = 95;
            }

            if(marks[i] == search) {
                System.out.printf("%d found at index %d%n" , search , i);
                found = true;
            }

        }
        System.out.printf("%d appears %d times.%n" , target , count);
        if(!found) {
            System.out.printf("%d not found.%n" , search);
        }

        System.out.println(Arrays.toString(marks));
        System.out.println(Arrays.toString(reverseIntArray(marks)));

    }

    public static int[] reverseIntArray(int[] array) {

        int temp;

        for(int i = 0; i< array.length/2; i++) {
            temp = array[i];
            array[i] = array[array.length - i -1];
            array[array.length - 1 - i] = temp;
        }

        return array;
    }
}
