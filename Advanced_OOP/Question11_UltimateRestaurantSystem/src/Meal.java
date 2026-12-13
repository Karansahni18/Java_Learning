public class Meal {

    private String mealName;

    private double basePrice;

    private Drink drink;

    private SideItem sideItem;

    public Meal(String mealName, double basePrice, Drink drink, SideItem sideItem) {
        this.mealName = mealName;
        this.basePrice = basePrice;
        this.drink = drink;
        this.sideItem = sideItem;
    }

    public void displayMeal() {
        System.out.println("Meal Name   : " + mealName);
        System.out.printf("Meal Price  : %.2f%n" , basePrice);
        drink.displayDrink();
        sideItem.displaySide();
    }

    public void prepareMeal() {
        System.out.println("Preparing meal...");
    }

    public void packMeal() {
        System.out.println("Packing meal...");
    }

    public double calculatePrice() {

        return basePrice + drink.getPrice() +  sideItem.getPrice();
    }

    public String getMealName() {
        return mealName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public Drink getDrink() {
        return drink;
    }

    public SideItem getSideItem() {
        return sideItem;
    }
}

class BurgerMeal extends Meal{


    public BurgerMeal(String mealName, double basePrice, Drink drink, SideItem sideItem) {
        super(mealName, basePrice, drink, sideItem);
    }

    @Override
    public void prepareMeal() {
        super.prepareMeal();
       System.out.println("Preparing " + getMealName() + "...");
       System.out.println("Grilling Patty...");
       System.out.println("Adding Cheese...");
       System.out.println("Adding Vegetables...");
       System.out.println("Burger Ready.");
}

    @Override
    public void packMeal() {
        super.packMeal();
        System.out.println("Wrapping " + getMealName() + "...");
        System.out.println("Packing " + getSideItem().getName() + "...");
        System.out.println("Packing " + getDrink().getName() + "...");
        System.out.println("Burger Meal Packed.");
    }

    @Override
    public double calculatePrice() {
        return super.calculatePrice() + 20;
    }
}

class PizzaMeal extends Meal{

    public PizzaMeal(String mealName, double basePrice, Drink drink, SideItem sideItem) {
        super(mealName, basePrice, drink, sideItem);
    }

    @Override
    public void prepareMeal() {
        super.prepareMeal();
        System.out.println("Preparing " + getMealName() + "...");
        System.out.println("Preparing Dough...");
        System.out.println("Adding Toppings...");
        System.out.println("Baking Pizza...");
        System.out.println("Pizza Ready.");
    }

    @Override
    public void packMeal() {
        super.packMeal();
        System.out.println("Packing Pizza Box...");
        System.out.println("Packing " + getSideItem().getName() + "...");
        System.out.println("Packing " + getDrink().getName() + "...");
        System.out.println("Pizza Meal Packed.");
    }

    @Override
    public double calculatePrice() {
        return super.calculatePrice() + 35;
    }
}

class PastaMeal extends Meal{

    public PastaMeal(String mealName, double basePrice, Drink drink, SideItem sideItem) {
        super(mealName, basePrice, drink, sideItem);
    }

    @Override
    public void prepareMeal() {
        super.prepareMeal();
        System.out.println("Boiling " + getMealName() + "...");
        System.out.println("Preparing Sauce...");
        System.out.println("Mixing...");
        System.out.println("Pasta Ready.");

    }

    @Override
    public void packMeal() {
        super.packMeal();
        System.out.println("Packing Pasta...");
        System.out.println("Packing " + getSideItem().getName() + "...");
        System.out.println("Packing " + getDrink().getName() + "...");
        System.out.println("Done.");
    }

    @Override
    public double calculatePrice() {
        return super.calculatePrice() + 25;
    }

}

class SaladMeal extends Meal{

    public SaladMeal(String mealName, double basePrice, Drink drink, SideItem sideItem) {
        super(mealName, basePrice, drink, sideItem);
    }

    @Override
    public void prepareMeal() {
        super.prepareMeal();
        System.out.println("Preparing " + getMealName() + "...");
        System.out.println("Cutting Vegetables...");
        System.out.println("Mixing Salad...");
        System.out.println("Adding Dressing...");
        System.out.println("Salad Ready.");
    }

    @Override
    public void packMeal() {
        super.packMeal();
        System.out.println("Packing Healthy Meal...");
        System.out.println("Packing " + getSideItem().getName() + "...");
        System.out.println("Packing " + getDrink().getName() + "...");
        System.out.println("Done.");
    }

    @Override
    public double calculatePrice() {

        return super.calculatePrice() + 10;
    }
}
