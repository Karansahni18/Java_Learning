public enum CoffeeSize {

    SMALL(120) ,
    MEDIUM(180) ,
    LARGE(250);

    private final int price;

    CoffeeSize(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}
