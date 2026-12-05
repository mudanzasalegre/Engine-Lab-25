package io.enginelab;
import java.util.Objects;
import java.util.function.Supplier;
/** Typed recipe; the supplier must produce fresh instances. */
public record PartBlueprint<T extends Component>(PartType type, Class<T> componentClass, Supplier<? extends T> constructor) {
    public PartBlueprint {
        Objects.requireNonNull(type); Objects.requireNonNull(componentClass); Objects.requireNonNull(constructor);
        if (!PartCompatibility.accepts(type, componentClass)) throw new IllegalArgumentException("Incompatible catalog type and model");
    }
    public T manufacture() {
        T part = componentClass.cast(Objects.requireNonNull(constructor.get()));
        PartCompatibility.require(type, part);
        return part;
    }
}
