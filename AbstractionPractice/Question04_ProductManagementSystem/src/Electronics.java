public abstract class Electronics extends Product{

    private int warrantyYears;

    public Electronics(String name, double basePrice, int numberOfItems ,
                       int warrantyYears) {
        super(name, basePrice, numberOfItems);
        this.warrantyYears = warrantyYears;
    }


    public int getWarrantyYears() {
        return warrantyYears;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Warranty years: " + getWarrantyYears());
    }
}
