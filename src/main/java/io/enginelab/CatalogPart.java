package io.enginelab;

/** Generic representation for parts without specialized behavior in 0.1.0. */
public final class CatalogPart extends Component {
    private final String function;
    public CatalogPart(Specification specification, String function) {
        super(specification);
        if (function == null || function.isBlank()) throw new IllegalArgumentException("Missing function");
        this.function = function;
    }
    @Override public String function() { return function; }
}
