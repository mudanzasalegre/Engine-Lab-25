package io.enginelab;

public final class Gasket extends MechanicalPart {
    private final double thicknessMm, maxCompressionMm;
    private double compressionMm;
    public Gasket(Specification spec, double thickness, double maxCompression) {
        super(spec); thicknessMm = PhysicalValues.positive(thickness); maxCompressionMm = PhysicalValues.positive(maxCompression);
        if (maxCompressionMm >= thicknessMm) throw new IllegalArgumentException("Compression must be below thickness");
    }
    public void compress(double mm) { requireOperational(); PhysicalValues.nonnegative(mm); if (mm > maxCompressionMm) throw new IllegalArgumentException("Compression limit exceeded"); compressionMm = mm; }
    public double effectiveThicknessMm() { return thicknessMm - compressionMm; }
    @Override public String function() { return "Seal mating surfaces"; }
}
