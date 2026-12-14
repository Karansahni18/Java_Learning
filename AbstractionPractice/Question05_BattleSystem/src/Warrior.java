public class Warrior extends Character{
    public Warrior(String name, int health, int attackPower, int defense, Weapon weapon) {
        super(name, health, attackPower, defense, weapon);
    }

    @Override
    protected int calculateDamage() {
        return getAttackPower() + 15;
    }

    @Override
    public void useSpecialAbility(Character enemy) {

        System.out.printf("%s uses POWER STRIKE!%n", getName());

        int damage = calculateDamage() * 2;

        enemy.takeDamage(damage);

        gainExperience(50);
    }
}
