import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {

        var list = new LinkedList<String>();

        list.addFirst("Java");
        list.addFirst("Python");
        list.addFirst("C++");
        list.addFirst("JavaScript");

        System.out.println(list);

        LinkedList<String> list2 = new LinkedList<>();

        list2.addLast("Java");
        list2.addLast("Python");
        list2.addLast("C++");
        list2.addLast("JavaScript");
        System.out.println(list2);

        System.out.println(list.getFirst());
        System.out.println(list.getLast());

        list.removeFirst();
        list.removeLast();
        System.out.println(list);

        if(list2.contains("Python")) {
            System.out.println("Python Found");
        } else {
            System.out.println("Python Not Found");
        }

        var numbers = new LinkedList<Integer>();
        for(int i = 1; i <= 10; i++) {
            if(i % 2 == 0) {
                numbers.addFirst(i);
            } else {
                numbers.addLast(i);
            }
        }
        System.out.println(numbers);

        printFirstAndLast(list2);

        removeFirstAndLastIfPossible(list2);
    }

    public static void printFirstAndLast(LinkedList<String> list) {

        if(list.isEmpty()) {
            System.out.println("List is Empty");
        } else {
            System.out.printf("First : %s%n" ,  list.getFirst());
            System.out.printf("Last  : %s%n" ,  list.getLast());
        }
    }

    public static void removeFirstAndLastIfPossible(LinkedList<String> list) {
        if(list.isEmpty()) {
            System.out.println("Nothing to Remove");
        } else if(list.size() == 1) {
            list.removeFirst();
        } else {
            list.removeFirst();
            list.removeLast();
        }
        System.out.println(list);
    }
}
