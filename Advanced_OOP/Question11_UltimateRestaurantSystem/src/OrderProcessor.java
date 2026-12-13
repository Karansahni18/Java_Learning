public class OrderProcessor {

    private static final double FESTIVAL_LIMIT = 500;
    private static final double FESTIVAL_DISCOUNT = 0.10;

    public void processOrder(Order order) {
        order.displayOrder();
        Meal meal = order.getMeal();
        meal.prepareMeal();
        meal.packMeal();
        double total =
                meal.calculatePrice();

        Drink drink = meal.getDrink();
        SideItem side = meal.getSideItem();
        String customer = order.getCustomerName();
        total = applyComboDiscount(meal,side,total);

        if(total > FESTIVAL_LIMIT) {
            double discount = total * FESTIVAL_DISCOUNT;

            total -= discount;

            System.out.printf("Festival Discount : -₹%.2f%n", discount);
        }

        if(customer.toUpperCase().startsWith("A")) {

            total -= 20;
            System.out.println("Special Customer Discount : -₹20");
        }

        if (meal.getMealName().contains("Salad")
                && drink.getName().equalsIgnoreCase("Water")) {

            total -= 25;

            System.out.println("Healthy Choice Discount : -₹25");
        }

        if(meal.getMealName().contains("Cheese")) {

            total += 15;

            System.out.println("Cheese Tax : +₹15");
        }

        if(meal.getMealName().contains("Pizza")
                && drink.getName().equalsIgnoreCase("Coke")) {

            total += 10;

            System.out.println("Cold Drink Tax : +₹10");
        }

        double gst = total * 0.05;

        total += gst;

        System.out.printf("GST : +₹%.2f%n", gst);

        System.out.println("\n========== RECEIPT ==========");
        System.out.println("Customer : " + customer);
        System.out.println("Meal     : " + meal.getMealName());
        System.out.printf("Final Price : ₹%.2f%n", total);
        System.out.println("=============================");
    }

    private double applyComboDiscount(Meal meal, SideItem side, double total) {
        if (meal.getMealName().contains("Burger")
                && side.getName().equalsIgnoreCase("Fries")) {

            System.out.println("Combo Discount Applied : -₹30");
            return total - 30;
        }
        return total;
    }
}
