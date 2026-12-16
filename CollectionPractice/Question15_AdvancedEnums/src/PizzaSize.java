public enum PizzaSize {

    SMALL(6),

    MEDIUM(9),

    LARGE(12);

    private final int size;
    PizzaSize(int size) {
        this.size = size;
    }

    public int getSize() {
        return size;
    }
}
