import java.util.function.Function;

public class ConverterImpl<T,U> implements Converter<T,U> {

    private final Function<T,U> conversionLogic;

    public ConverterImpl(Function<T, U> conversionLogic) {
        this.conversionLogic = conversionLogic;
    }

    @Override
    public U convert(T value) {
        if(value == null) {
            return null;
        }

        return conversionLogic.apply(value);
    }
}
