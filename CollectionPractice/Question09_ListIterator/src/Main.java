import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Main {

    public static void main(String[] args) {

        ArrayList<String> fruits = new ArrayList<>(List.of(
                "Apple",
                "Banana",
                "Orange",
                "Mango"
        ));

        printListIterator(fruits);
        System.out.println();
        printListIteratorBackward(fruits);
        System.out.println();
        replaceWord(fruits, "Banana" , "Pineapple");
        printListIterator(fruits);
        System.out.println();
        insertWord(fruits , "Orange" , "Kiwi");
        printListIterator(fruits);
        System.out.println();
        printWordGreaterThanFive(fruits);
        System.out.println();
        printForwardAndBackward(fruits);
        System.out.println();
        ArrayList<String> animals = new ArrayList<>(List.of("Cat" ,
                "Elephant" , "Dog" , "Tiger"));
        printListIterator(animals);
        System.out.println();
        replaceShortWords(animals , 5 , "Animal");
        printListIterator(animals);
        System.out.println();
        ArrayList<String> words2 = new ArrayList<>(List.of("Apple" ,
                "Banana"));
        printListIterator(words2);
        System.out.println();
        duplicateWords(words2);
        printListIterator(words2);

    }

    public static void printListIterator(List<String> list) {

        ListIterator<String> iterator = list.listIterator();

        while(iterator.hasNext()) {
            String word = iterator.next();
            System.out.println(word);
        }
    }

    public static void printListIteratorBackward(List<String> list) {

        ListIterator<String> iterator = list.listIterator(list.size());
        while(iterator.hasPrevious()) {
            String word = iterator.previous();
            System.out.println(word);
        }
    }

    public static void replaceWord(List<String> list , String word , String replaceWord) {

        ListIterator<String> iterator = list.listIterator();
        while(iterator.hasNext()) {
//            String nextWord = iterator.next();
            if(iterator.next().equals(word)) {
                iterator.set(replaceWord);
            }
        }
    }

    public static void insertWord(List<String> list , String word , String insertWord) {
        ListIterator<String> iterator = list.listIterator();
        while(iterator.hasNext()) {
            String nextWord = iterator.next();
            if(nextWord.equals(word)) {
                iterator.previous();
                iterator.add(insertWord);
                iterator.next();
            }
        }
    }

    public static void printWordGreaterThanFive(List<String> list) {
        ListIterator<String> iterator = list.listIterator();
        while(iterator.hasNext()) {
            String nextWord = iterator.next();
            if(nextWord.length() > 5) {
                System.out.println(nextWord);
            }
        }
    }

    public static void printForwardAndBackward(List<String> list) {
        ListIterator<String> iterator = list.listIterator();
        System.out.println("Forward : ");
        while(iterator.hasNext()) {
            String nextWord = iterator.next();
            System.out.println(nextWord);
        }
        System.out.println();
        System.out.println("Backward : ");
        while(iterator.hasPrevious()) {
            String previousWord = iterator.previous();
            System.out.println(previousWord);
        }
    }

    public static void replaceShortWords(List<String> list ,
                                         int length , String replacement) {
        ListIterator<String> iterator = list.listIterator();
        while(iterator.hasNext()) {
            String nextWord = iterator.next();
            if(nextWord.length() < length) {
                iterator.set(replacement);
            }
        }
    }

    public static void duplicateWords(List<String> list) {
        ListIterator<String> iterator = list.listIterator();
        while(iterator.hasNext()) {
            String current = iterator.next();
            iterator.add(current);
        }
    }
}
