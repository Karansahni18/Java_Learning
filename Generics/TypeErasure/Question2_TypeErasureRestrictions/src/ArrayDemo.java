public class ArrayDemo<T> {

    public void printArray(T[] array) {

        System.out.println("Array runtime type: "
                + array.getClass().getSimpleName());

        for (T value : array) {
            System.out.println(value);
        }
    }
}