public class Main {

    public static void main(String[] args) {

        Command.systemInfo();

        Command start = () -> System.out.println("Starting server");
        Command stop = () -> System.out.println("Stopping server");
        Command restart = () -> System.out.println("Restarting server");

        run(start);
        run(stop);
        run(restart);
    }

    public static void run(Command command) {

        command.execute();
        command.log();

    }
}
@FunctionalInterface
interface Command {
    void execute();

    default void log() {
        System.out.println("Command executed");
    }

    static void systemInfo() {
        System.out.println("Command System");
    }
}