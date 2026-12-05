package io.enginelab;

/** Individual electric actuator, not a complete vehicle powertrain. */
public final class ElectricMotor extends Component implements Switchable, Rotatable {
    private boolean on;
    private double angle;
    public ElectricMotor(Specification specification) { super(specification); }
    @Override public void switchOn() { requireOperational(); on = true; }
    @Override public void switchOff() { on = false; }
    @Override public boolean isOn() { return on && operational(); }
    @Override public void rotate(double degrees) {
        if (!isOn()) throw new IllegalStateException("Motor not energized");
        if (!Double.isFinite(degrees)) throw new IllegalArgumentException("Invalid angle");
        angle = ((angle + degrees % 360) % 360 + 360) % 360;
    }
    @Override public double angle() { return angle; }
    @Override public String function() { return "Convert electrical energy into rotation"; }
}
