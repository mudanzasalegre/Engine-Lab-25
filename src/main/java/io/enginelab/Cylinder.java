package io.enginelab;

import java.util.Objects;
public final class Cylinder extends MechanicalPart {
    private final CylinderGeometry geometry;
    private final Tolerance boreTolerance;
    public Cylinder(Specification spec, CylinderGeometry geometry, Tolerance boreTolerance) {
        super(spec); this.geometry = Objects.requireNonNull(geometry); this.boreTolerance = Objects.requireNonNull(boreTolerance);
        if (Double.compare(geometry.boreMm(), boreTolerance.nominalMm()) != 0) throw new IllegalArgumentException("Nominal bore mismatch");
    }
    public CylinderGeometry geometry() { return geometry; }
    public Tolerance boreTolerance() { return boreTolerance; }
    public boolean acceptsBore(double measuredMm) { return boreTolerance.accepts(measuredMm); }
    @Override public String function() { return "Guide piston motion and contain combustion pressure"; }
}
