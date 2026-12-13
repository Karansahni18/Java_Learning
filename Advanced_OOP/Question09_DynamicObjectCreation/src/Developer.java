public class Developer extends Employee {

    @Override
    public void work() {
        super.work();
        System.out.println(getClass().getSimpleName() + " is writing code.");
    }

    @Override
    public void calculateBonus() {
//        super.calculateBonus();
        System.out.println(getClass().getSimpleName() + " Bonus : $5000");
    }
}
