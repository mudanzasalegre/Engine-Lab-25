package io.enginelab;

import java.util.Objects;
import java.util.function.Supplier;
/** Typed manufacturing recipe. A supplier must return a fresh component on each call. */
public record PartBlueprint<T extends Component>(PartType type, Class<T> componentClass, Supplier<? extends T> constructor) {
    public PartBlueprint { Objects.requireNonNull(type); Objects.requireNonNull(componentClass); Objects.requireNonNull(constructor); }
    public T manufacture() { return componentClass.cast(Objects.requireNonNull(constructor.get())); }
}
