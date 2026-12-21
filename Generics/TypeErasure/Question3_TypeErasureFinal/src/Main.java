public class Main {

    public static void main(String[] args) {

        TypeInspector<String> inspector =
                new TypeInspector<>(String.class);

        System.out.println(
                inspector.isType("Hello")
        );

        System.out.println(
                inspector.isType(100)
        );

        System.out.println();

        String[] names = {
                "Karan",
                "Alex",
                "John"
        };

        inspector.inspectArray(names);
    }
}