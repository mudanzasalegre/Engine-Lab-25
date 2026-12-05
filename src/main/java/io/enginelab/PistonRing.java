package io.enginelab;

public final class PistonRing extends MechanicalPart {
    private final double nominalGapMm;
    public PistonRing(Specification spec, double gapMm) { super(spec); nominalGapMm = PhysicalValues.positive(gapMm); }
    public double nominalGapMm() { return nominalGapMm; }
    @Override public String function() { return "Seal piston-to-cylinder clearance or control oil"; }
}
