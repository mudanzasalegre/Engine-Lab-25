package io.enginelab;

public final class Bearing extends MechanicalPart implements Lubricable {
    private double pressureBar;
    private final double ratedLoadN;
    public Bearing(Specification spec, double ratedLoadN) { super(spec); this.ratedLoadN = PhysicalValues.positive(ratedLoadN); }
    @Override public void lubricate(double pressureBar) { requireOperational(); this.pressureBar = PhysicalValues.nonnegative(pressureBar); }
    @Override public double oilPressureBar() { return pressureBar; }
    public boolean supports(double loadN) { return operational() && PhysicalValues.nonnegative(loadN) <= ratedLoadN; }
    @Override public String function() { return "Support moving shafts and reduce friction"; }
}
