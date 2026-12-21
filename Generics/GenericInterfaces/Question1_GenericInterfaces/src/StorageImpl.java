public class StorageImpl<T> implements Storage<T> {

    private T value;

    @Override
    public void store(T value) {
        this.value = value;
    }

    @Override
    public T retrieve() {
        return value;
    }
}
