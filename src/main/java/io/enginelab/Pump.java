package io.enginelab;

public final class Pump extends Component implements Switchable {
    private final double displacementMlPerRev;
    private boolean on;
    public Pump(Specification spec, double displacement) { super(spec); displacementMlPerRev = PhysicalValues.positive(displacement); }
    @Override public void switchOn() { requireOperational(); on = true; }
    @Override public void switchOff() { on = false; }
    @Override public boolean isOn() { return on && operational(); }
    public double idealFlowLitresPerMinute(double rpm) { PhysicalValues.nonnegative(rpm); return isOn() ? PhysicalValues.finite(displacementMlPerRev / 1000 * rpm) : 0; }
    @Override public String function() { return "Displace fluid"; }
}
