public abstract class Grocery extends Product{

    private int expiryDays;

    public Grocery(String name, double basePrice, int numberOfItems ,
                   int expiryDays) {
        super(name, basePrice, numberOfItems);
        this.expiryDays = expiryDays;
    }


    public int getExpiryDays() {
        return expiryDays;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("Expiry : %d days%n" , getExpiryDays());
    }
}
