package io.enginelab;

public final class ExhaustValve extends Valve {
    public ExhaustValve() { super("ExhaustValve"); }
    @Override public String function() { return "Release exhaust gases"; }
}
