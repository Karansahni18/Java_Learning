public enum Planet {

    EARTH(9.8),

    MOON(1.62),

    MARS(3.72);

    private final double gravity;
    Planet(double gravity) {
        this.gravity = gravity;
    }

    public double getGravity() {
        return gravity;
    }
}
