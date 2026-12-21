import java.util.function.Function;

public class Container<T> {

    private T value;

    public <U> Container(U input , Function<U, T> converter) {

        this.value = converter.apply(input);
    }

    public T getValue() {
        return value;
    }
}
