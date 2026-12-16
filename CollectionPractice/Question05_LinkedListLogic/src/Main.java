import java.util.LinkedList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        LinkedList<String> cities = new LinkedList<>(List.of("Delhi" ,
                "Mumbai" , "Jaipur" , "Pune"));

        printForward(cities);
        System.out.println();
        printReverse(cities);
        System.out.println();
//        removeCity(cities, "Delhi");
//        System.out.println(cities);
//        moveFirstToLast(cities);
//        printForward(cities);
        moveLastToFirst(cities);
        printForward(cities);

        LinkedList<String> alphabets = new LinkedList<>(List.of("A" , "B" , "C",
                "B" , "A"));

        System.out.println(isPalindrome(alphabets));

        LinkedList<String> alphabets2 = new LinkedList<>(List.of("A" , "B" , "C",
                "D"));
        swapFirstAndLast(alphabets2);
        printForward(alphabets2);

        LinkedList<String> alphabets3 = new LinkedList<>(List.of("A" , "B" , "C",
                "D" , "E"));
        rotateLeft(alphabets3);
        System.out.println(alphabets3);
    }

    public static void printForward(List<String> list){
        for(String city : list) {
            System.out.println(city);
        }
    }

    public static void printReverse(List<String> list) {
        for(int i = list.size() - 1; i >= 0; i--) {
            System.out.println(list.get(i));
        }
    }

    public static void removeCity(List<String> list , String city){
        if(list.contains(city)){
            list.remove(city);
        } else {
            System.out.println("City Not Found");
        }
    }

    public static void moveFirstToLast(List<String> list) {

        String first = list.getFirst();
        for(int i = 0; i < list.size() - 1; i++) {
            list.set(i , list.get(i + 1));
        }
        list.set(list.size() - 1 , first);
    }

    public static void moveLastToFirst(List<String> list) {
        String last = list.getLast();
        for(int i = list.size() - 1; i > 0; i--) {
            list.set( i, list.get(i - 1));
        }
        list.set(0, last);
    }

    public static boolean isPalindrome(List<String> list) {
        for(int i = 0; i < list.size() / 2; i++) {
            if(!(list.get(i).equals(list.get(list.size() - i - 1)))) {
                return false;
            }
        }

        return true;
    }

    public static void swapFirstAndLast(List<String> list) {
        String first = list.getFirst();
        String last = list.getLast();
        list.set(0, last);
        list.set(list.size() - 1, first);
    }

    public static void rotateLeft(List<String> list) {
        moveFirstToLast(list);
    }
}
