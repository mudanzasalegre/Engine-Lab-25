package io.enginelab;

public class Shaft extends MechanicalPart implements Rotatable {
    private double angle;
    public Shaft(Specification spec) { super(spec); }
    @Override public final void rotate(double degrees) { requireOperational(); PhysicalValues.finite(degrees); angle = ((angle + degrees % 360) % 360 + 360) % 360; }
    @Override public final double angle() { return angle; }
    @Override public String function() { return "Transmit rotation"; }
}
