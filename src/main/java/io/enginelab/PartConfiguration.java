package io.enginelab;

import java.util.Objects;
/** Explicit nominal inputs; never silently infer engineering specifications. */
public record PartConfiguration(Specification specification, double primary, double secondary, int count) {
    public PartConfiguration { Objects.requireNonNull(specification); PhysicalValues.finite(primary); PhysicalValues.finite(secondary); if (count < 0) throw new IllegalArgumentException("Negative count"); }
}
