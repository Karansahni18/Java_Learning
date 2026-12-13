public class Designer extends Employee {

    @Override
    public void work() {
        super.work();
        System.out.println(getClass().getSimpleName() + " is designing.");
    }

    @Override
    public void calculateBonus() {
//        super.calculateBonus();
        System.out.println(getClass().getSimpleName() + " Bonus : $2000");
    }
}
