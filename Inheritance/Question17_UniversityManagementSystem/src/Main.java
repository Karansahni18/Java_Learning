public class Main {

    public static void main(String[] args) {

        Person person1 =
                new Student(
                        "Karan",
                        22,
                        8.75);

        Person person2 =
                new Professor(
                        "Rahul",
                        40,
                        85000);

        person1.displayInfo();
        System.out.printf("Annual Reward : %.2f%n",
                person1.calculateReward());

        System.out.println();

        person2.displayInfo();
        System.out.printf("Annual Reward : %.2f%n",
                person2.calculateReward());
    }
}