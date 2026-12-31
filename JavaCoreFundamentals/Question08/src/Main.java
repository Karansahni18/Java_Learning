import java.math.BigDecimal;
import java.math.RoundingMode;

public class Main {

    public static void main(String[] args) {

    }

    public static BigDecimal calculateRatio(
            BigDecimal numerator,
            BigDecimal denominator,
            int scale,
            RoundingMode roundingMode) {


        if(numerator == null || denominator == null || roundingMode == null) {
            throw new IllegalArgumentException("Inputs cannot be null");
        }

        if(denominator.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }

        if(scale < 0) {
            throw new IllegalArgumentException("Scale cannot be negative");
        }

        return numerator.divide(denominator, scale, roundingMode);
    }
}
