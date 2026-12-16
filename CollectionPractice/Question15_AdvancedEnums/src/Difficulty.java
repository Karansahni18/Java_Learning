public enum Difficulty {

    EASY("*") ,
    MEDIUM("*".repeat(2)) ,
    HARD("*".repeat(3));

    private final String difficulty;
    Difficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getDifficulty() {
        return difficulty;
    }
}
