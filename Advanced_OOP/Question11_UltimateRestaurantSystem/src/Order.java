public class Order {

    private String customerName;

    private Meal meal;

    public Order(String customerName, Meal meal) {
        this.customerName = customerName;
        this.meal = meal;
    }

    public void displayOrder() {
        System.out.println("Customer : " + customerName);
        meal.displayMeal();
    }

    public Meal getMeal() {
        return meal;
    }

    public String getCustomerName() {
        return customerName;
    }
}
