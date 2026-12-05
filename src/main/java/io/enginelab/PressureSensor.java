package io.enginelab;

public final class PressureSensor extends Sensor<Double> {
    private final double maxBar;
    public PressureSensor(Specification spec, double maxBar) { super(spec); this.maxBar = PhysicalValues.positive(maxBar); }
    @Override protected void validate(Double value) { if (PhysicalValues.nonnegative(value) > maxBar) throw new IllegalArgumentException("Outside sensor range"); }
}
