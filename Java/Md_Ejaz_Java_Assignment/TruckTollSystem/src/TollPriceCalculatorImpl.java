import java.math.BigDecimal;
import java.math.RoundingMode;

public class TollPriceCalculatorImpl implements TollPriceCalculator{
    private static final BigDecimal AXLE_RATE =
            new BigDecimal("5");
    private static final BigDecimal WEIGHT_RATE =
            new BigDecimal("10");
    private static final BigDecimal WEIGHT_UNIT =
            new BigDecimal("500");

    @Override
    public BigDecimal calculateToll(Truck truck) {
        BigDecimal axleCharge = AXLE_RATE.multiply(
                BigDecimal.valueOf(truck.getAxles())
        );
        BigDecimal weightUnits = BigDecimal.valueOf(
                truck.getWeight()
        ).divide(WEIGHT_UNIT, 4, RoundingMode.HALF_UP);
        BigDecimal weightCharge = WEIGHT_RATE.multiply(weightUnits);
        return axleCharge.add(weightCharge)
                .setScale(2, RoundingMode.HALF_UP);
    }
}

