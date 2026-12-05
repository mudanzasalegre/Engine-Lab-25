package io.enginelab;

public final class Crankshaft extends MechanicalPart implements Rotatable {
    private double angle;
    public Crankshaft() { super(new Specification("Crankshaft", Material.STEEL, 12)); }
    @Override public void rotate(double degrees) {
        requireOperational();
        if (!Double.isFinite(degrees)) throw new IllegalArgumentException("Invalid angle");
        angle = ((angle + degrees % 360) % 360 + 360) % 360;
    }
    @Override public double angle() { return angle; }
    @Override public String function() { return "Convert reciprocation into rotation"; }
}
