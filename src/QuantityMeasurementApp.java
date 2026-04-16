public class QuantityMeasurementApp {

    // 🔹 Enum for Units (conversion to base unit: FEET)
    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0);

        private final double toFeetFactor;

        LengthUnit(double toFeetFactor) {
            this.toFeetFactor = toFeetFactor;
        }

        public double toBase(double value) {
            return value * toFeetFactor;
        }
    }

    // 🔹 Generic Quantity Class
    static class Quantity {
        private final double value;
        private final LengthUnit unit;

        public Quantity(double value, LengthUnit unit) {
            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }
            this.value = value;
            this.unit = unit;
        }

        // Convert to base unit (feet)
        private double toBaseUnit() {
            return unit.toBase(value);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Quantity other = (Quantity) obj;

            return Double.compare(this.toBaseUnit(), other.toBaseUnit()) == 0;
        }

        @Override
        public int hashCode() {
            return Double.hashCode(toBaseUnit());
        }
    }

    // 🔹 Static methods (backward compatibility)

    public static boolean compareFeet(double v1, double v2) {
        return new Quantity(v1, LengthUnit.FEET)
                .equals(new Quantity(v2, LengthUnit.FEET));
    }

    public static boolean compareInches(double v1, double v2) {
        return new Quantity(v1, LengthUnit.INCH)
                .equals(new Quantity(v2, LengthUnit.INCH));
    }

    public static boolean compare(double v1, LengthUnit u1, double v2, LengthUnit u2) {
        return new Quantity(v1, u1)
                .equals(new Quantity(v2, u2));
    }

    // 🔹 Main Method
    public static void main(String[] args) {

        // Same unit comparisons
        System.out.println("1 ft == 1 ft → " + compareFeet(1.0, 1.0));
        System.out.println("1 in == 1 in → " + compareInches(1.0, 1.0));

        // Cross-unit comparison (NEW in UC3)
        System.out.println("1 ft == 12 in → " +
                compare(1.0, LengthUnit.FEET, 12.0, LengthUnit.INCH));
    }
}