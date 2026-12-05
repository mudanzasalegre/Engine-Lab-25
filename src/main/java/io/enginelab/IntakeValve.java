package io.enginelab;

public final class IntakeValve extends Valve {
    public IntakeValve() { super("IntakeValve"); }
    @Override public String function() { return "Admit air"; }
}
