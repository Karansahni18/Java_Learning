public class Manager extends Employee {

    private int teamSize;

    public Manager(String name , double salary, int teamSize) {
        super(name , salary);
        this.teamSize = teamSize;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Team Size : " + teamSize);
    }

    @Override
    public double calculateBonus() {
        return calculatePercentageBonus(0.10)
                + (teamSize * 1000);
    }
}
