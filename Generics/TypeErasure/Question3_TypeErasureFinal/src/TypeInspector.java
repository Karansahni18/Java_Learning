public class TypeInspector<T> {

    private Class<T> type;

    public TypeInspector(Class<T> type) {
        this.type = type;
    }

    public boolean isType(Object value) {
        return type.isInstance(value);
    }

    public void inspectArray(T[] array) {
        System.out.println("Array runtime type: "
                + array.getClass().getSimpleName());

        for (T value : array) {
            System.out.println(value);
        }
    }
}