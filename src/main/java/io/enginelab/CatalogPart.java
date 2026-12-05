package io.enginelab;

import java.util.Objects;
/** Generic physical instance with catalog identity; no invented mechanical behavior. */
public final class CatalogPart extends Component {
    private final PartType type;
    private final String function;
    public CatalogPart(PartType type, Specification specification) {
        super(specification);
        this.type = Objects.requireNonNull(type);
        this.function = type.system() + " component: " + type.name();
    }
    public PartType type() { return type; }
    @Override public String function() { return function; }
}
