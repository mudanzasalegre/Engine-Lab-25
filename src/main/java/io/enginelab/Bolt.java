package io.enginelab;

public final class Bolt extends MechanicalPart {
    private final double diameterMm, pitchMm, lengthMm, maxTorqueNm;
    private double appliedTorqueNm;
    public Bolt(Specification spec, double diameter, double pitch, double length, double maxTorque) {
        super(spec); diameterMm = PhysicalValues.positive(diameter); pitchMm = PhysicalValues.positive(pitch); lengthMm = PhysicalValues.positive(length); maxTorqueNm = PhysicalValues.positive(maxTorque);
        if (pitchMm >= diameterMm) throw new IllegalArgumentException("Invalid thread pitch");
    }
    public double diameterMm() { return diameterMm; }
    public double pitchMm() { return pitchMm; }
    public double lengthMm() { return lengthMm; }
    public double appliedTorqueNm() { return appliedTorqueNm; }
    public void tighten(double torqueNm) { requireOperational(); PhysicalValues.nonnegative(torqueNm); if (torqueNm > maxTorqueNm) throw new IllegalArgumentException("Nominal torque limit exceeded"); appliedTorqueNm = torqueNm; }
    @Override public String function() { return "Provide threaded fastening"; }
}
