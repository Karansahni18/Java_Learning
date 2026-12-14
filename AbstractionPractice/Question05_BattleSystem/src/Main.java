public class Main {

    public static void main(String[] args) {

        Character warrior =
                new Warrior(
                        "Arthur",
                        120,
                        30,
                        10,
                        Weapon.SWORD
                );

        Character mage =
                new Mage(
                        "Merlin",
                        90,
                        25,
                        5,
                        Weapon.STAFF
                );

        Character archer =
                new Archer(
                        "Robin",
                        100,
                        22,
                        8,
                        Weapon.BOW
                );

        warrior.addItem(new Item("Health Potion",50));

        warrior.addItem(new Item("Iron Shield",150));

        mage.addItem(new Item("Magic Scroll",300));

        archer.addItem(new Item("Arrow Bundle",100));

        System.out.println("=== Initial Status ===");
        warrior.displayStatus();
        mage.displayStatus();
        archer.displayStatus();

        System.out.println();

//        System.out.println("=== Battle Begins ===");
//
//        warrior.attack(mage);
//
//        mage.attack(archer);
//
//        archer.attack(warrior);
//
//        System.out.println();
//
//        warrior.useSpecialAbility(mage);
//
//        mage.useSpecialAbility(warrior);
//
//        archer.useSpecialAbility(mage);
//
//        System.out.println();
//
//        System.out.println("=== Final Status ===");
//
//        warrior.displayStatus();
//
//        mage.displayStatus();
//
//        archer.displayStatus();
//
//        System.out.println("Inventory Print");
//        warrior.printInventory();
//
//        mage.printInventory();
//
//        archer.printInventory();

        BattleArena.startBattle(
                warrior,
                mage);
        BattleArena.startBattle(
                mage,
                archer);
        BattleArena.startBattle(
                warrior,
                archer);
    }
}