public class Main {

    public static void main(String[] args) {

        CombinedTask task = () -> {
            System.out.println("Executing core system backup...");
        };

        task.execute();
        task.log();
    }
}

@FunctionalInterface
interface Task {
    void execute();
}

@FunctionalInterface
interface AdvancedTask extends Task {
    // your code

    @Override
    void execute();

    static void randomMethod() {
        System.out.println("random method");
    }
}

interface Logging {
    default void log() {
        System.out.println("Log: Task execution completed successfully.");
    };
}

@FunctionalInterface
interface CombinedTask extends AdvancedTask, Logging {

}