package io.enginelab;

import java.util.Objects;
/** Explicit catalog provenance, including specialized models shared by multiple part types. */
public record ManufacturedPart<T extends Component>(PartType type, T component) {
    public ManufacturedPart { Objects.requireNonNull(type); Objects.requireNonNull(component); }
    public static <T extends Component> ManufacturedPart<T> from(PartBlueprint<T> blueprint) {
        return new ManufacturedPart<>(blueprint.type(), blueprint.manufacture());
    }
}
