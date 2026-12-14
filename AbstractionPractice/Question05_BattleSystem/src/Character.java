import java.util.ArrayList;

public abstract class Character {

    private String name;
    private int health;
    private int attackPower;
    private int defense;
    private int level = 1;
    private int experience = 0;

    private Weapon weapon;

    private ArrayList<Item> inventory;

    public Character(String name, int health, int attackPower, int defense,
                     Weapon weapon) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
        this.defense = defense;
        this.weapon = weapon;
        inventory = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public int getDefense() {
        return defense;
    }

    public int getLevel() {
        return level;
    }

    public int getExperience() {
        return experience;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public ArrayList<Item> getInventory() {
        return inventory;
    }

    public void displayStatus() {
        System.out.println("-".repeat(30));
        System.out.println("Name : " + getName());
        System.out.println("HP : " + getHealth());
        System.out.println("Attack : " + getAttackPower());
        System.out.println("Defense : " + getDefense());
        System.out.println("Level : " + getLevel());
        System.out.println("Experience : " + getExperience());
        System.out.println("Weapon : " + getWeapon());
        System.out.printf("Inventory : %d items%n" , getInventory().size());
        System.out.println("-".repeat(30));
    }

    public void heal(int amount) {
        if(amount <= 0) {
            System.out.println("Invalid amount");
        } else {
            health += amount;
            System.out.printf("%s healed by %d HP.%n" , getName(), amount);
        }
    }

    public void takeDamage(int damage) {
        if(damage <= 0) {
            System.out.println("Invalid damage");
        } else if(damage <= getDefense()) {
            System.out.printf(
                    "%s blocked all damage!%n",
                    getName());
        } else {
            int damageTaken = damage - getDefense();
            health -= damageTaken;
            if(health < 0) {
                health = 0;
            }
            System.out.printf("%s took damage and lost %d HP.%n" ,
                    getName() , damageTaken);
        }
    }

    public void gainExperience(int xp) {
        if(xp <= 0) {
            System.out.println("Invalid xp");
        } else {
            experience += xp;
            if(getExperience() >= 100) {
                while(experience >= 100) {
                    experience -= 100;
                    level++;

                    System.out.printf("%s reached Level %d!%n",
                            getName(),
                            level);
                }
            }
        }
    }

    public void attack(Character enemy) {

        System.out.printf("%s attacks %s with %s!%n",
                getName(),
                enemy.getName(),
                getWeapon());

        int damage = calculateDamage();

        System.out.printf("Damage dealt: %d%n", damage);

        enemy.takeDamage(damage);

        gainExperience(20);
    }

    protected abstract int calculateDamage();

    public abstract void useSpecialAbility(Character enemy);

    public void addItem(Item item) {

        inventory.add(item);

        System.out.printf("%s obtained %s.%n" , getName() , item.getName());
    }

    public void printInventory() {

        System.out.println("-".repeat(30));
        System.out.println(getName() + "'s Inventory");

        if(inventory.isEmpty()) {
            System.out.println("Empty");
        } else {
            for(Item item : inventory) {
                System.out.printf("- %s (Value : %d)%n",
                        item.getName(),
                        item.getValue());
            }
        }

        System.out.println("-".repeat(30));
    }
}
