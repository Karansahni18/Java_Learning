import java.math.BigInteger;

public class Main {

    public static void main(String[] args) {

        System.out.println(factorial(10000));

    }

    public static BigInteger factorial(int n) {

        if(n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        }

        BigInteger result = BigInteger.ONE;
        for(int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }
}
