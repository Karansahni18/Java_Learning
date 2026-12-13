public class Main {

    public static void main(String[] args) {

        Drink coke = new Drink("Coke",40);

        SideItem fries = new SideItem("Fries",70);

        Meal burger =
                new BurgerMeal("Cheese Burger",250,coke,fries);

        Drink pepsi =
                new Drink("Pepsi",35);

        SideItem garlicBread =
                new SideItem("Garlic Bread",80);

        Meal pizza =
                new PizzaMeal("Veg Pizza",350,
                        pepsi,garlicBread);

        OrderProcessor processor =
                new OrderProcessor();

        processor.processOrder(new Order("Karan",burger));

        System.out.println();

        processor.processOrder(new Order("Rahul",pizza));
    }
}