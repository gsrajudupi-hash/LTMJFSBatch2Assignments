
public class Truck {
        private final String truckId;
        private final String make;
        private final int axles;
        private final double weight;
        public Truck(String truckId, String make, int axles, double weight) {
            if (truckId == null || truckId.isBlank()) {
                throw new IllegalArgumentException("Truck ID cannot be empty");
            }
            if (make == null || make.isBlank()) {
                throw new IllegalArgumentException("Truck make cannot be empty");
            }
            if (axles <= 0) {
                throw new IllegalArgumentException("Axles must be greater than zero");
            }
            if (!Double.isFinite(weight) || weight <= 0) {
                throw new IllegalArgumentException("Weight must be positive");
            }
            this.truckId = truckId;
            this.make = make;
            this.axles = axles;
            this.weight = weight;
        }

        public String getTruckId() {
            return truckId;
        }
        public String getMake() {
            return make;
        }
        public int getAxles() {
            return axles;
        }
        public double getWeight() {
            return weight;
        }
}

