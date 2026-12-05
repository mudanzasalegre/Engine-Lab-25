package io.enginelab;

import java.util.Optional;
import java.util.Objects;
/** A typed observation source; no physical signal synthesis yet. */
public abstract class Sensor<T> extends Component {
    private T reading;
    protected Sensor(Specification spec) { super(spec); }
    protected abstract void validate(T value);
    public final void sample(T value) { requireOperational(); validate(Objects.requireNonNull(value)); reading = value; }
    public final Optional<T> reading() { return Optional.ofNullable(reading); }
    @Override public String function() { return "Observe a physical quantity"; }
}
