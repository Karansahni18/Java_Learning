public class Manager extends Employee{

    @Override
    public void work() {
        super.work();
        System.out.println(getClass().getSimpleName() + " is managing a team.");
    }

    @Override
    public void calculateBonus() {
//        super.calculateBonus();
        System.out.println(getClass().getSimpleName() + " Bonus : $8000");
    }
}
