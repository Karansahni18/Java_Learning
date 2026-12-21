public class NumberProcessor <T extends Number> implements Processor<T>{

    @Override
    public double process(T value) {
        return value.doubleValue();
    }
}
