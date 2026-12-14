public class BattleArena {

    public static void startBattle(Character player1, Character player2) {

        System.out.println("=".repeat(40));
        System.out.println("         BATTLE STARTS");
        System.out.printf("%s VS %s%n",
                player1.getName(),
                player2.getName());
        System.out.println("=".repeat(40));

        int round = 1;

        while (player1.getHealth() > 0 && player2.getHealth() > 0) {

            System.out.printf("%n---------- Round %d ----------%n", round);

            player1.attack(player2);

            if (player2.getHealth() > 0) {
                player2.attack(player1);
            }

            round++;
        }

        Character winner;

        if (player1.getHealth() > 0) {
            winner = player1;
        } else {
            winner = player2;
        }

        rewardWinner(winner);

        System.out.println();
        System.out.println("=".repeat(40));
        System.out.println("       BATTLE FINISHED");
        System.out.println("=".repeat(40));

        System.out.printf("Winner : %s%n", winner.getName());

        winner.displayStatus();
        winner.printInventory();
    }

    private static void rewardWinner(Character winner) {

        System.out.println();
        System.out.println("Rewards");

        winner.gainExperience(100);

        winner.addItem(new Item("Victory Chest", 500));

        System.out.println(winner.getName() + " received 100 XP.");

        System.out.println(winner.getName() +
                " received a Victory Chest.");
    }
}