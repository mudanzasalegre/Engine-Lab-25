package io.enginelab;

public final class Spring extends MechanicalPart {
    private final double stiffnessNPerMm, maxCompressionMm;
    private double compressionMm;
    public Spring(Specification spec, double stiffness, double maxCompression) {
        super(spec); stiffnessNPerMm = PhysicalValues.positive(stiffness); maxCompressionMm = PhysicalValues.positive(maxCompression);
        PhysicalValues.finite(stiffness * maxCompression);
    }
    public void compress(double mm) { requireOperational(); PhysicalValues.nonnegative(mm); if (mm > maxCompressionMm) throw new IllegalArgumentException("Travel exceeded"); compressionMm = mm; }
    public double forceN() { return stiffnessNPerMm * compressionMm; }
    public double compressionMm() { return compressionMm; }
    @Override public String function() { return "Store elastic energy"; }
}
