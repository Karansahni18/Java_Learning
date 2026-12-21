public class TypeChecker<T> {

    private Class<T> type;

    public TypeChecker(Class<T> type) {
        this.type = type;
    }

    public boolean isCorrectType(Object value) {
        return type.isInstance(value);
    }
}