package io.enginelab;

public final class Camshaft extends Shaft {
    private final double liftMm;
    public Camshaft(Specification spec, double liftMm) { super(spec); this.liftMm = PhysicalValues.positive(liftMm); }
    /** Idealized cosine lobe, centered at zero degrees; not a real cam profile. */
    public double idealLiftMm() { return liftMm * (1 + Math.cos(Math.toRadians(angle()))) / 2; }
    @Override public String function() { return "Actuate valves through cam lobes"; }
}
