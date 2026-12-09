import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class TollBooth {
        private final TollPriceCalculatorImpl tollCalculator;
        private final List<Truck> trucksSinceLastCollection =
                new ArrayList<>();
        private BigDecimal totalReceipts = BigDecimal.ZERO;
        public TollBooth(TollPriceCalculatorImpl tollCalculator) {
            this.tollCalculator = tollCalculator;
        }
        // Process truck arrival
        public void processTruck(Truck truck) {
            BigDecimal toll = tollCalculator.calculateToll(truck);
            trucksSinceLastCollection.add(truck);
            totalReceipts = totalReceipts.add(toll);
            displayTruckDetails(truck, toll);
        }
        // Display truck details
        private void displayTruckDetails(
                Truck truck, BigDecimal toll) {
            System.out.println("\n========================================");
            System.out.println("             TRUCK ARRIVAL");
            System.out.println("========================================");
            System.out.println("Truck ID      : " + truck.getTruckId());
            System.out.println("Truck Make    : " + truck.getMake());
            System.out.println("Number of Axles: " + truck.getAxles());
            System.out.println("Total Weight  : " + truck.getWeight() + " kg");
            System.out.println("Toll Due      : $" + toll);
            System.out.println("========================================");
        }
        // Display current totals
        public void displayTotals() {
            System.out.println("\n========================================");
            System.out.println("      TOTALS SINCE LAST COLLECTION");
            System.out.println("========================================");
            System.out.println("Total Trucks   : "
                    + trucksSinceLastCollection.size());
            System.out.println("Total Receipts : $"
                    + totalReceipts.setScale(2, RoundingMode.HALF_UP));
            System.out.println("========================================");
        }
        // Collect receipts and reset counters
        public void collectReceipts() {
            System.out.println("\n========================================");
            System.out.println("          COLLECTING RECEIPTS");
            System.out.println("========================================");
            System.out.println("Total Trucks   : "
                    + trucksSinceLastCollection.size());
            System.out.println("Total Receipts : $"
                    + totalReceipts.setScale(2, RoundingMode.HALF_UP));
            System.out.println("========================================");
            // Reset internal counters
            trucksSinceLastCollection.clear();
            totalReceipts = BigDecimal.ZERO;
            System.out.println("\nTotals have been reset.");
        }
    }
