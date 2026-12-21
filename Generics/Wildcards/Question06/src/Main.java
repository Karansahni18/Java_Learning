import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> names = new ArrayList<>();
        names.add("Karan");
        names.add("Ayush");
        names.add("Hardik");

        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        List<Dog> dogs = new ArrayList<>();
        dogs.add(new Dog("Bruno"));
        dogs.add(new Dog("Max"));
        dogs.add(new Dog("Rocky"));

        printList(names);
        printList(numbers);
        printList(dogs);

        swapFirstTwo(names);
        swapFirstTwo(numbers);
        swapFirstTwo(dogs);

        printList(names);
        printList(numbers);
        printList(dogs);

    }

    public static void swapFirstTwo(List<?> list) {

        swapHelper(list);
    }

    private static <T> void swapHelper(List<T> list) {

        T first = list.get(0);
        T second = list.get(1);

        list.set(0 , second);
        list.set(1 , first);
    }

    public static <T> void printList(List<T> list) {

        for(T t : list) {
            System.out.println(t);
        }
        System.out.println();
    }

//    public static void mystery(List<?> list) {
//
//        Object a = list.get(0);
//        Object b = list.get(1);
//
//        list.set(0, a);   // ?
//        list.set(1, b);   // ?
//    }

//    public static void mystery(List<?> list) {
//
//        list.set(0, list.get(0));
//    }
}
