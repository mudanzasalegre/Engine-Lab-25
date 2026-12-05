package io.enginelab;

public final class TemperatureSensor extends Sensor<Double> {
    private final double minC, maxC;
    public TemperatureSensor(Specification spec, double minC, double maxC) {
        super(spec); if (PhysicalValues.finite(minC) < -273.15 || PhysicalValues.finite(maxC) <= minC) throw new IllegalArgumentException("Invalid range"); this.minC = minC; this.maxC = maxC;
    }
    @Override protected void validate(Double value) { if (PhysicalValues.finite(value) < minC || value > maxC) throw new IllegalArgumentException("Outside sensor range"); }
}
