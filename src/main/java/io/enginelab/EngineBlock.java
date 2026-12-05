package io.enginelab;

import java.util.Objects;
/** Structural design only; does not own assembled cylinders yet. */
public final class EngineBlock extends MechanicalPart {
    private final int cylinderCount;
    private final CylinderGeometry geometry;
    public EngineBlock(Specification spec, int cylinderCount, CylinderGeometry geometry) {
        super(spec); if (cylinderCount <= 0) throw new IllegalArgumentException("Invalid cylinder count");
        this.cylinderCount = cylinderCount; this.geometry = Objects.requireNonNull(geometry);
        PhysicalValues.positive(cylinderCount * geometry.sweptVolumeCc());
    }
    public int cylinderCount() { return cylinderCount; }
    public CylinderGeometry geometry() { return geometry; }
    public double displacementCc() { return cylinderCount * geometry.sweptVolumeCc(); }
    @Override public String function() { return "Support the engine structure"; }
}
