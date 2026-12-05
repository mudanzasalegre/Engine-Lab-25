package io.enginelab;

/** Inclusive dimensional limits in millimetres. */
public record Tolerance(double nominalMm, double lowerDeviationMm, double upperDeviationMm) {
    public Tolerance {
        PhysicalValues.positive(nominalMm);
        PhysicalValues.finite(lowerDeviationMm);
        PhysicalValues.finite(upperDeviationMm);
        if (lowerDeviationMm > upperDeviationMm) throw new IllegalArgumentException("Reversed limits");
        PhysicalValues.positive(nominalMm + lowerDeviationMm);
        PhysicalValues.positive(nominalMm + upperDeviationMm);
    }
    public double minimumMm() { return nominalMm + lowerDeviationMm; }
    public double maximumMm() { return nominalMm + upperDeviationMm; }
    public boolean accepts(double measuredMm) {
        PhysicalValues.positive(measuredMm);
        return measuredMm >= minimumMm() && measuredMm <= maximumMm();
    }
}
