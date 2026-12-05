package io.enginelab;

public final class Seal extends MechanicalPart {
    private final double ratedPressureBar;
    public Seal(Specification spec, double ratedPressureBar) { super(spec); this.ratedPressureBar = PhysicalValues.positive(ratedPressureBar); }
    public boolean holds(double differentialBar) { PhysicalValues.nonnegative(differentialBar); return operational() && differentialBar <= ratedPressureBar; }
    @Override public String function() { return "Contain fluid across an interface"; }
}
