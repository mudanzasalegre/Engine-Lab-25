package io.enginelab;

public final class CylinderHead extends MechanicalPart {
    private final int cylinderCount, intakeValvesPerCylinder, exhaustValvesPerCylinder;
    public CylinderHead(Specification spec, int cylinders, int intake, int exhaust) {
        super(spec); if (cylinders <= 0 || intake <= 0 || exhaust <= 0) throw new IllegalArgumentException("Invalid head layout");
        Math.multiplyExact(cylinders, Math.addExact(intake, exhaust));
        cylinderCount = cylinders; intakeValvesPerCylinder = intake; exhaustValvesPerCylinder = exhaust;
    }
    public int cylinderCount() { return cylinderCount; }
    public int valveCount() { return cylinderCount * (intakeValvesPerCylinder + exhaustValvesPerCylinder); }
    @Override public String function() { return "Close cylinders and provide gas exchange passages"; }
}
