package io.enginelab;

import java.util.UUID;
/** Immutable observation of a mutable physical instance. */
public record ComponentSnapshot(UUID id, Specification specification, double wear, double temperatureC, Condition condition) {
    public static ComponentSnapshot of(Component component) {
        return new ComponentSnapshot(component.id(), component.specification(), component.wear(), component.temperatureC(), component.condition());
    }
}
