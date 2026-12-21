import java.util.function.Function;

public class ConverterImpl<T,U> implements Converter<T,U> {

    private Function<T, U> converter;

    public ConverterImpl(Function<T, U> converter) {
        this.converter = converter;
    }

    @Override
    public U convert(T value) {

        return converter.apply(value);
    }
}
