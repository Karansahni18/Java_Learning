public class SafeVarargsDemo {

    @SafeVarargs
    public static <T> void printItems(T... items) {

        System.out.println(
                "Runtime array type: "
                        + items.getClass().getSimpleName()
        );

        for (T item : items) {
            System.out.println(
                    item + " -> "
                            + item.getClass().getSimpleName()
            );
        }
    }

    public static void main(String[] args) {

        printItems("Karan", "Alex", "John");

        System.out.println();

        printItems(10, 20, 30);

        System.out.println();

        printItems(10.5, 20.5, 30.5);
    }
}