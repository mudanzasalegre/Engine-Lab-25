package io.enginelab;

import java.util.Objects;

/** Creates independent instances. Generic parts require explicit nominal specifications. */
public final class PartFactory {
    private PartFactory() {}
    public static Component create(PartType type, Specification specification) {
        Objects.requireNonNull(type);
        Objects.requireNonNull(specification);
        return new CatalogPart(type, specification);
    }
    public static Component reference(PartType type) {
        return switch (Objects.requireNonNull(type)) {
            case Piston -> new Piston(86);
            case Crankshaft -> new Crankshaft();
            case IntakeValve -> new IntakeValve();
            case ExhaustValve -> new ExhaustValve();
            case SparkPlug -> new SparkPlug();
            case FuelInjector -> new FuelInjector();
            default -> throw new IllegalArgumentException("Supply an explicit specification for " + type);
        };
    }
}
