public class Developer extends Employee{

    private int completedProjects;

    public Developer(String name, double salary, int completedProjects) {
        super(name, salary);
        this.completedProjects = completedProjects;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Completed Projects : " + completedProjects);
    }

    @Override
    public double calculateBonus() {
        return calculatePercentageBonus(0.05)
                + (completedProjects * 2000);
    }
}
