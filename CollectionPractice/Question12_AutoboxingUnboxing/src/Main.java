import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Main {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>(List.of(20,30));
        numbers.add(40);
        numbers.addLast(50);
        numbers.addFirst(10);

        printNumbers(numbers);
        System.out.println();
        System.out.println("Sum = " + findSum(numbers));
        System.out.println("Average = " + findAverage(numbers));
        ArrayList<Integer> numbers2 = new ArrayList<>(List.of(5,100,-20,45));
        numbers2.add(32);
        numbers2.addLast(68);
        numbers2.addFirst(-54);
        numbers2.add(2,29);
        System.out.println();
        printNumbers(numbers2);
        System.out.printf("Largest = %d%n" , findLargest(numbers2));
        ArrayList<Integer> numbers3 = new ArrayList<>(List.of(10,-5,20,-100,40));
        replaceNegativeNumbersWithZero(numbers3);
        printNumbers(numbers3);
        System.out.println();
        countEvenAndOdd(numbers2);
        System.out.println();
        ArrayList<Integer> numbers4 = new ArrayList<>(List.of(10,50,40,30));
        System.out.println("Second Largest : " + findSecondLargest(numbers4));

    }

    public static void printNumbers(List<Integer> numbers) {

        for(Integer number : numbers) {
            System.out.println(number);
        }
    }

    public static int findSum(List<Integer> numbers) {
        int sum = 0;

        for(int number : numbers) {
            sum += number;
        }

        return sum;
    }

    public static double findAverage(List<Integer> numbers) {

        return (double) findSum(numbers) / numbers.size();
    }

    public static int findLargest(List<Integer> numbers) {

        int largest = numbers.getFirst();

        for(int number : numbers) {
            if(number > largest) {
                largest = number;
            }
        }

        return largest;
    }

    public static void replaceNegativeNumbersWithZero(List<Integer> numbers) {

        ListIterator<Integer> iterator = numbers.listIterator();
        while(iterator.hasNext()) {
            int nextNumber = iterator.next();
            if(nextNumber < 0) {
                iterator.set(0);
            }
        }
    }

    public static void countEvenAndOdd(List<Integer> numbers) {

        int evenCount = 0;
        int oddCount = 0;

        for(int number : numbers) {
            if(number % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.printf("Even : %d%n" , evenCount);
        System.out.format("Odd  : %d%n" , oddCount);
    }

    public static Integer findSecondLargest(List<Integer> numbers) {

        int largest = numbers.getFirst();
        int secondLargest = Integer.MIN_VALUE;
        boolean isFound = false;

        for(int number : numbers) {
            if(number > largest) {
                secondLargest = largest;
                largest = number;
                isFound = true;
            } else if(number > secondLargest && number < largest) {
                secondLargest = number;
                isFound = true;
            }
        }

        if(!isFound) {
            return null;
        }

        return secondLargest;
    }
}
