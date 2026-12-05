package io.enginelab;

public final class Filter extends Component {
    private double capturedGrams;
    private final double capacityGrams;
    public Filter(Specification specification, double capacityGrams) {
        super(specification);
        if (!Double.isFinite(capacityGrams) || capacityGrams <= 0) throw new IllegalArgumentException("Invalid capacity");
        this.capacityGrams = capacityGrams;
    }
    public double capture(double grams) {
        requireOperational();
        if (!Double.isFinite(grams) || grams < 0) throw new IllegalArgumentException("Invalid mass");
        double accepted = Math.min(grams, capacityGrams - capturedGrams);
        capturedGrams = Math.min(capacityGrams, capturedGrams + accepted);
        return accepted;
    }
    public double loading() { return capturedGrams / capacityGrams; }
    @Override public String function() { return "Capture contaminants up to nominal capacity"; }
}
