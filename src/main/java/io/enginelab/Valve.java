package io.enginelab;

public abstract class Valve extends MechanicalPart {
    private boolean open;
    protected Valve(String name) { super(new Specification(name, Material.STEEL, 0.05)); }
    public final void open() { requireOperational(); open = true; }
    public final void close() { requireOperational(); open = false; }
    public final boolean isOpen() { return open; }
}
