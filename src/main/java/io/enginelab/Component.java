package io.enginelab;

import java.util.Objects;
import java.util.UUID;

/** Identity and mutable condition are deliberately separate from specifications. */
public abstract class Component {
    private final UUID id = UUID.randomUUID();
    private final Specification specification;
    private double wear;
    protected Component(Specification specification) {
        this.specification = Objects.requireNonNull(specification);
    }
    public final UUID id() { return id; }
    public final Specification specification() { return specification; }
    public final double wear() { return wear; }
    public final boolean operational() { return wear < 100; }
    protected final void requireOperational() {
        if (!operational()) throw new IllegalStateException("Component worn out");
    }
    public final void accumulateWear(double percent) {
        if (!Double.isFinite(percent) || percent < 0) throw new IllegalArgumentException("Invalid wear");
        wear = Math.min(100, wear + percent);
    }
    public abstract String function();
    @Override public final String toString() {
        return specification.name() + " [" + id + "] wear=" + wear + "%";
    }
}
