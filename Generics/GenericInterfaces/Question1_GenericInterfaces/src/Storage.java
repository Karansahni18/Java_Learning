public interface Storage <T>{

    void store(T value);

    T retrieve();
}
