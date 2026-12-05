package io.enginelab;

public final class Piston extends MechanicalPart implements LinearMotion {
    private final double strokeMm;
    private double positionMm;
    public Piston(double strokeMm) {
        super(new Specification("Piston", Material.ALUMINIUM, 0.4));
        if (!Double.isFinite(strokeMm) || strokeMm <= 0) throw new IllegalArgumentException("Invalid stroke");
        this.strokeMm = strokeMm;
    }
    @Override public void moveTo(double mm) {
        requireOperational();
        if (!Double.isFinite(mm) || mm < 0 || mm > strokeMm) throw new IllegalArgumentException("Outside stroke");
        positionMm = mm;
    }
    @Override public double positionMm() { return positionMm; }
    public double strokeMm() { return strokeMm; }
    @Override public String function() { return "Transmit combustion force"; }
}
