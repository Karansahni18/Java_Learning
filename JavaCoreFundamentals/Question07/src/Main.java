import java.math.BigDecimal;
import java.math.RoundingMode;

public class Main {

    public static void main(String[] args) {

    }

    public static BigDecimal calculateFinalAmount(
            String unitPrice,
            int quantity,
            String discountRate,
            String taxRate) {

        if(unitPrice == null || discountRate == null || taxRate == null) {
            throw new IllegalArgumentException("Inputs cannot be null.");
        }

        if(quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }

        BigDecimal price = new BigDecimal(unitPrice);
        BigDecimal discount = new BigDecimal(discountRate);
        BigDecimal tax = new BigDecimal(taxRate);

        if(price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative.");
        }

        if(discount.compareTo(BigDecimal.ZERO) < 0 || discount.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("Discount rate must be between 0 and 1.");
        }

        if(tax.compareTo(BigDecimal.ZERO) < 0 || tax.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("Tax rate must be between 0 and 1.");
        }

        BigDecimal subtotal = price.multiply(BigDecimal.valueOf(quantity));
        BigDecimal discountFactor = BigDecimal.ONE.subtract(discount);
        BigDecimal discountedSubtotal = subtotal.multiply(discountFactor);

        BigDecimal taxFactor = BigDecimal.ONE.add(tax);
        BigDecimal finalAmount = discountedSubtotal.multiply(taxFactor);
        return finalAmount.setScale(2, RoundingMode.HALF_UP);
    }

}
