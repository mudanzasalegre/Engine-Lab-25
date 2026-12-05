package io.enginelab;

public final class ConnectingRod extends MechanicalPart {
    private final double lengthMm;
    private double axialForceN;
    public ConnectingRod(Specification specification, double lengthMm) {
        super(specification);
        if (!Double.isFinite(lengthMm) || lengthMm <= 0) throw new IllegalArgumentException("Invalid length");
        this.lengthMm = lengthMm;
    }
    public double lengthMm() { return lengthMm; }
    public double axialForceN() { return axialForceN; }
    public void applyForce(double newtons) {
        requireOperational();
        if (!Double.isFinite(newtons)) throw new IllegalArgumentException("Invalid force");
        axialForceN = newtons;
    }
    @Override public String function() { return "Transmit axial force between piston and crankshaft"; }
}
