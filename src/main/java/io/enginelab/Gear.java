package io.enginelab;

public final class Gear extends Shaft {
    private final int teeth;
    public Gear(Specification spec, int teeth) { super(spec); if (teeth < 3) throw new IllegalArgumentException("Invalid tooth count"); this.teeth = teeth; }
    public int teeth() { return teeth; }
    public double ratioTo(Gear driven) { return (double) driven.teeth / teeth; }
    @Override public String function() { return "Transmit rotation through teeth"; }
}
