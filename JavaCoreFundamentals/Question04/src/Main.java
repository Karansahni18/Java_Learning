import java.util.Random;

public class Main {

    public static void main(String[] args) {



    }

    public static int randomIntInclusive(int min, int max) {

        if(min > max) {
            throw new IllegalArgumentException("max must be greater than min");
        }

        Random random = new Random();

        return (int) random.nextLong((long) min, (long) max + 1L);
    }
}
