import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

    }

    public static List<Integer> generateNumbers(long seed, int count,
                                                int min, int max) {

        if(count < 0) {
            throw new IllegalArgumentException("count cannot be negative");
        }

        if(min > max) {
            throw new IllegalArgumentException("min cannot be greater than max");
        }

        Random random = new Random(seed);
        long bound = (long) max + 1L;

        return random.longs(count,min,bound)
                .mapToInt(v -> (int) v)
                .boxed()
                .toList();

    }
}
