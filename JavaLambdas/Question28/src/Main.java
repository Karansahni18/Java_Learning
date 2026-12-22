import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.function.Function;

public class Main {

    public static void main(String[] args) {


        List<String> filePaths = List.of(
                "data/users.txt",
                "data/products.txt",
                "data/orders.txt"
        );

        List<String> contents = filePaths.stream().map(unchecked(path ->
                Files.readString(Path.of(path)))).toList();

        System.out.println("Files processed successfully: " + contents.size());
    }

    @FunctionalInterface
    interface ThrowingFunction<T, R> {
        R apply(T value) throws Exception;
    }

    public static <T,R> Function<T,R> unchecked(ThrowingFunction<T,R> function) {

        return value -> {
            try {
                return function.apply(value);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        };
    }
}
