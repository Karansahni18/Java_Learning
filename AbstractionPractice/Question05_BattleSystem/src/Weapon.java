public enum Weapon {

    SWORD(15) ,
    STAFF(10) ,
    BOW(8);

    private final int bonusDamage;

    Weapon(int bonusDamage) {
        this.bonusDamage = bonusDamage;
    }

    public int getBonusDamage() {
        return bonusDamage;
    }

}
