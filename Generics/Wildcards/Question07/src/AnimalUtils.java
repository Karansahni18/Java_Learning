import java.util.List;

public class AnimalUtils {

    public static void printAnything(List<?> list) {

        for (Object o : list) {
            System.out.println(o);
        }
        System.out.println();
    }

    public static void printAnimals(List<? extends Animal> animals) {

        for (Animal a : animals) {
            System.out.println(a);
        }
        System.out.println();
    }

    public static void addDogs(List<? super Dog> list) {

        list.add(new Dog("Bruno"));
        list.add(new Dog("Mars"));
        list.add(new Dog("Patrick"));
    }

    public static <T> void copy (
            List<? extends T> list1,
            List<? super T> list2
    ) {

        for (T t : list1) {
            list2.add(t);
        }
    }

    public static void swapFirstTwo(List<?> list) {
        swapHelper(list);
    }

    private static <T> void swapHelper(List<T> list) {

        T first = list.get(0);
        T second = list.get(1);

        list.set(0, second);
        list.set(1, first);
    }
}
