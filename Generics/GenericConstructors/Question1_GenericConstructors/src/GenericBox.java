public class GenericBox<T> {

    private T value;

    public <U> GenericBox(U input) {

        System.out.println("Input: " + input);
        System.out.println("Input Type: " + input.getClass().getSimpleName());

        // Don't worry about assigning input to value yet.
    }

    public T getValue() {
        return value;
    }
}