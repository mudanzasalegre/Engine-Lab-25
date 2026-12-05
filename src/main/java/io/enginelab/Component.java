package io.enginelab;

import java.util.Objects;
import java.util.UUID;

/** A physical instance, independent of its immutable specification. Not thread-safe. */
public abstract class Component {
    private final UUID id = UUID.randomUUID();
    private final Specification specification;
    private double wear;
    private double temperatureC = 20;
    protected Component(Specification specification) { this.specification = Objects.requireNonNull(specification); }
    public final UUID id() { return id; }
    public final Specification specification() { return specification; }
    public final double wear() { return wear; }
    public final double temperatureC() { return temperatureC; }
    public final Condition condition() { return wear >= 100 ? Condition.FAILED : wear >= 80 ? Condition.WORN : Condition.SERVICEABLE; }
    public final boolean operational() { return condition() != Condition.FAILED; }
    protected final void requireOperational() { if (!operational()) throw new IllegalStateException("Component worn out"); }
    public final void accumulateWear(double percent) {
        if (!Double.isFinite(percent) || percent < 0) throw new IllegalArgumentException("Invalid wear");
        wear = Math.min(100, wear + percent);
    }
    public final void measureTemperature(double celsius) {
        if (!Double.isFinite(celsius) || celsius < -273.15) throw new IllegalArgumentException("Invalid temperature");
        temperatureC = celsius;
    }
    public abstract String function();
    @Override public final String toString() { return specification.name() + " [" + id + "] wear=" + wear + "%"; }
}
