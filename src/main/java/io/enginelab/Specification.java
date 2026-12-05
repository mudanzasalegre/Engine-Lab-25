package io.enginelab;

/** Nominal educational properties, not manufacturer data. */
public record Specification(String name, Material material, double massKg) {
    public Specification {
        if (name == null || name.isBlank() || material == null || !Double.isFinite(massKg) || massKg <= 0)
            throw new IllegalArgumentException("Invalid specification");
    }
}
