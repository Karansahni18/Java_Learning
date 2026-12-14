public class Mage extends  Character{
    public Mage(String name, int health, int attackPower, int defense, Weapon weapon) {
        super(name, health, attackPower, defense, weapon);
    }

    @Override
    protected int calculateDamage() {
        return getAttackPower() + (getLevel() * 10);
    }

    @Override
    public void useSpecialAbility(Character enemy) {

        System.out.printf("%s casts FIREBALL!%n", getName());

        int damage = calculateDamage() + 20;

        enemy.takeDamage(damage);

        gainExperience(50);
    }
}
