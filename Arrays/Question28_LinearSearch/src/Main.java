public class Main {

    public static void main(String[] args) {

        int[] numbers = {10,20,30,20,40,20};

        System.out.println(linearSearch(numbers,20));
        System.out.println(linearSearch(numbers,100));
        System.out.println();
        boolean contains20 = contains(numbers,20);
        boolean contains100 = contains(numbers,100);
        System.out.println(contains20);
        System.out.println(contains100);
        System.out.println();
        findAllOccurrences(numbers,20);
        findAllOccurrences(numbers,100);
    }

    public static int linearSearch(int[] array , int target) {

        for(int i = 0; i < array.length; i++) {
            if(array[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public static boolean contains(int[] array, int target) {

        for(int i = 0; i < array.length; i++) {
            if(array[i] == target) {
                return true;
            }
        }
        return false;
    }

    public static void findAllOccurrences(int[] array, int target) {

        boolean flag = false;
        for(int i = 0; i < array.length; i++) {
            if(array[i] == target) {
                System.out.printf("Found at index %d%n" , i);
                flag = true;
            }
        }
        if(!flag) {
            System.out.println("No match");
        }
    }
}
