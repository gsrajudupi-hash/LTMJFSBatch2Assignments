import java.math.BigDecimal;

public interface TollPriceCalculator {
    BigDecimal calculateToll(Truck truck);
}
