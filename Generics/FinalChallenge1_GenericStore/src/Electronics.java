public class Electronics extends Product{

    private String brand;

    public Electronics(String id, String name, double price,String brand) {
        super(id, name, price);
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }
}
