package io.enginelab;

/** Nominal circular cylinder geometry, independent of assembly. */
public record CylinderGeometry(double boreMm, double strokeMm) {
    public CylinderGeometry {
        PhysicalValues.positive(boreMm); PhysicalValues.positive(strokeMm);
        PhysicalValues.positive(Math.PI / 4 * boreMm * boreMm * strokeMm / 1000);
    }
    public double sweptVolumeCc() { return Math.PI / 4 * boreMm * boreMm * strokeMm / 1000; }
    public double clearanceVolumeCc(double compressionRatio) {
        if (PhysicalValues.finite(compressionRatio) <= 1) throw new IllegalArgumentException("Compression ratio must exceed one");
        return PhysicalValues.positive(sweptVolumeCc() / (compressionRatio - 1));
    }
}
