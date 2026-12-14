public class Archer extends Character{
    public Archer(String name, int health, int attackPower, int defense, Weapon weapon) {
        super(name, health, attackPower, defense, weapon);
    }

    @Override
    protected int calculateDamage() {
        return getAttackPower() + getWeapon().getBonusDamage();
    }

    @Override
    public void useSpecialAbility(Character enemy) {

        System.out.printf("%s uses RAPID SHOT!%n", getName());

        enemy.takeDamage(calculateDamage());

        enemy.takeDamage(calculateDamage() / 2);

        gainExperience(50);
    }
}
