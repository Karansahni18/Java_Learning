public class GenericBox<T> {

    private T value;

    public GenericBox(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void printValue(){
        System.out.println("Value:" + value);
        System.out.println("Runtime type:" + value.getClass().getSimpleName());
    }

}
