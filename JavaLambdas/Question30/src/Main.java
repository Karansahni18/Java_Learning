import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;

public class Main {

    public static void main(String[] args) {

        List<String> records = List.of(
                "1,Karan",
                "2,Rahul",
                "INVALID",
                "3,Priya",
                "4,Aman",
                "BROKEN",
                "5,Neha"
        );

        ThrowingFunction<String,User> parseUser = record -> {
            String[] parts = record.split(",");
            if(parts.length != 2) {
                throw new Exception("Invalid user record: " + record);
            }
            try {
                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                return new User(id, name);
            } catch (NumberFormatException e) {
                throw new Exception("Invalid user record: " + record, e);
            }
        };

        records.stream().map(lift(parseUser))
                .flatMap(Optional::stream)
                .forEach(uncheckedConsumer(user -> {
                    System.out.println("Imported: " + user);
                }));
    }

    public static <T, R> Function<T, R> unchecked(
            ThrowingFunction<T, R> function) {

        return value -> {
            try {
                return (function.apply(value));
            } catch (RuntimeException e) {
                throw e;
            }catch (Exception e) {
                throw new RuntimeException(e);
            }
        };
    }

    public static <T> Consumer<T> uncheckedConsumer(
            ThrowingConsumer<T> consumer) {

        return value -> {
            try {
                 consumer.accept(value);
            } catch (RuntimeException e) {
                throw e;
            }catch (Exception e) {
                throw new RuntimeException(e);
            }
        };
    }

    public static <T, R> Function<T, Optional<R>> lift(ThrowingFunction<T, R> function) {
        return value -> {
            try {
                return Optional.ofNullable(function.apply(value));
            } catch (Exception e) {
                return Optional.empty();
            }
        };
    }
}

class User {
    private final int id;
    private final String name;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "'}";
    }
}

@FunctionalInterface
interface ThrowingFunction<T, R> {
    R apply(T value) throws Exception;
}

@FunctionalInterface
interface ThrowingConsumer<T> {
    void accept(T value) throws Exception;
}