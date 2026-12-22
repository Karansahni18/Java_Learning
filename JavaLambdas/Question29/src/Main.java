import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class Main {

    public static void main(String[] args) {

        List<String> transactionAmounts = List.of(
                "1500.50",
                "2500.00",
                "INVALID",
                "4200.75",
                "ERROR",
                "1800.25",
                "5000.00"
        );

        List<Double> transactionContent = transactionAmounts.stream().map(
                safe(Double::parseDouble)).flatMap(Optional::stream)
                .filter(amount -> amount >= 2000.0)
                .sorted().toList();


        System.out.println("Valid processed transactiona: " + transactionContent);
    }

    @FunctionalInterface
    interface SafeFunction<T,R> {
        R apply(T value);
    }

    public static <T,R>Function<T, Optional<R>> safe (SafeFunction<T,R> function) {

        return value -> {
            try {
                return Optional.of(function.apply(value));
            } catch (Exception e) {
                return Optional.empty();
            }
        };
    }
}
