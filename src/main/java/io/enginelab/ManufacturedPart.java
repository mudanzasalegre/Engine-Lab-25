package io.enginelab;
import java.util.Objects;
public record ManufacturedPart<T extends Component>(PartType type, T component) {
    public ManufacturedPart { Objects.requireNonNull(type); PartCompatibility.require(type, component); }
    public static <T extends Component> ManufacturedPart<T> from(PartBlueprint<T> blueprint) {
        return new ManufacturedPart<>(blueprint.type(), blueprint.manufacture());
    }
}
