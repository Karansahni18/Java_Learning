public class BoxInspector {


    public static void inspect(Box<?> box) {

        System.out.println("Value: " + box.getValue());
        System.out.println("Type: " + box.getClass().getName());

    }
}
