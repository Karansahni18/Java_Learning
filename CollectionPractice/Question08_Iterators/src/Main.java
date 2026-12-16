import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        ArrayList<String> fruits = new ArrayList<>(List.of(
                "Apple",
                "Banana",
                "Orange",
                "Mango"
        ));

        ArrayList<Integer> numbers = new ArrayList<>(List.of(
                1,2,3,4,5,6,7,8,9,10
        ));

        printIterator(fruits);
        System.out.println();
        printIteratorGreaterThanFive(fruits);
        System.out.println();
        removeIterator(fruits);
        printIterator(fruits);
        System.out.println();
        removeEveryEvenNumber(numbers);
        System.out.println(numbers);
        System.out.println();
        System.out.println("Number of fruits : " + countFruits(fruits));
        System.out.println();
        System.out.printf("Longest Word : %s%n" , findLongestWord(fruits));
        System.out.println();

        ArrayList<String> animals = new ArrayList<>(List.of("Cat" ,
                "Elephant" , "Dog" , "Tiger"));
//        printIterator(animals);
//        System.out.println();
//        removeShortWords(animals,5);
//        printIterator(animals);
//        System.out.println();
        System.out.println(containsWord(animals , "Cat"));
        System.out.println(containsWord(animals , "cat"));
        System.out.println(containsWord(animals , "Lion"));

    }

    public static void printIterator(List<String> lists) {
        Iterator<String> iterator = lists.iterator();
        while(iterator.hasNext()) {
            String list = iterator.next();
            System.out.println(list);
        }
    }

    public static void printIteratorGreaterThanFive(List<String> lists) {

        Iterator<String> iterator = lists.iterator();
        while(iterator.hasNext()) {
            String list = iterator.next();
            if(list.length() > 5) {
                System.out.println(list);
            }
        }
    }

    public static void removeIterator(List<String> lists) {
        Iterator<String> iterator = lists.iterator();
        while(iterator.hasNext()) {
            String list = iterator.next();
            if(list.startsWith("B")) {
                iterator.remove();
            }
        }
    }

    public static void removeEveryEvenNumber(List<Integer> numbers) {
        Iterator<Integer> iterator = numbers.iterator();
        while(iterator.hasNext()) {
            Integer number = iterator.next();
            if(number % 2 == 0) {
                iterator.remove();
            }
        }
    }

    public static int countFruits(List<String> lists) {
        Iterator<String> iterator = lists.iterator();
        int count = 0;
        while(iterator.hasNext()) {
            count++;
            iterator.next();
        }

        return count;
    }

    public static String findLongestWord(List<String> lists) {
        String longestWord = "";

        Iterator<String> iterator = lists.iterator();
        while(iterator.hasNext()) {
            String list = iterator.next();
            if(list.length() > longestWord.length()) {
                longestWord = list;
            }
        }

        return longestWord;
    }

    public static void removeShortWords(List<String> lists , int length) {
        Iterator<String> iterator = lists.iterator();
        while(iterator.hasNext()) {
            String list = iterator.next();
            if(list.length() < length) {
                iterator.remove();
            }
        }
    }

    public static boolean containsWord(ArrayList<String> lists, String word) {

        Iterator<String> iterator = lists.iterator();
        while(iterator.hasNext()) {
            String list = iterator.next();
            if(list.equalsIgnoreCase(word)) {
                return true;
            }
        }

        return false;
    }
}
