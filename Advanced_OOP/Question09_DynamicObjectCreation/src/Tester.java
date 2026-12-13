public class Tester extends Employee{

    @Override
    public void work() {
        super.work();
        System.out.println(getClass().getSimpleName() + " is testing software.");
    }

    @Override
    public void calculateBonus() {
//        super.calculateBonus();
        System.out.println(getClass().getSimpleName() + " Bonus : $3000");
    }
}
