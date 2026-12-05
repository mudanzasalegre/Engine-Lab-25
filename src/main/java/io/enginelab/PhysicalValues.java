package io.enginelab;

final class PhysicalValues {
    private PhysicalValues() {}
    static double positive(double v) { if (!Double.isFinite(v) || v <= 0) throw new IllegalArgumentException("Expected positive finite value"); return v; }
    static double nonnegative(double v) { if (!Double.isFinite(v) || v < 0) throw new IllegalArgumentException("Expected nonnegative finite value"); return v; }
    static double finite(double v) { if (!Double.isFinite(v)) throw new IllegalArgumentException("Expected finite value"); return v; }
}
