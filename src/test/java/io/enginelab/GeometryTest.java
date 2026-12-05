package io.enginelab;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class GeometryTest {
    private final Specification spec = new Specification("Fixture", Material.STEEL, 1);
    @Test void displacement() { var g = new CylinderGeometry(86,86); var b = new EngineBlock(spec,4,g); assertEquals(1998.23,b.displacementCc(),0.1); assertEquals(g.sweptVolumeCc()/9,g.clearanceVolumeCc(10),1e-9); }
    @Test void invalidGeometry() { assertThrows(IllegalArgumentException.class, () -> new CylinderGeometry(0,86)); assertThrows(IllegalArgumentException.class, () -> new CylinderGeometry(Double.MAX_VALUE,86)); }
    @Test void tolerance() { var t = new Tolerance(86,-0.01,0.02); assertTrue(t.accepts(t.minimumMm())); assertTrue(t.accepts(t.maximumMm())); assertFalse(t.accepts(86.03)); }
    @Test void cylinder() { var g = new CylinderGeometry(86,86); var c = new Cylinder(spec,g,new Tolerance(86,-0.01,0.01)); assertTrue(c.acceptsBore(86)); assertThrows(IllegalArgumentException.class, () -> new Cylinder(spec,g,new Tolerance(85,0,0.01))); }
    @Test void head() { assertEquals(16,new CylinderHead(spec,4,2,2).valveCount()); assertThrows(IllegalArgumentException.class, () -> new CylinderHead(spec,4,0,2)); }
    @Test void bolt() { var b = new Bolt(spec,10,1.5,50,40); b.tighten(30); assertThrows(IllegalArgumentException.class, () -> b.tighten(41)); assertEquals(30.0,b.appliedTorqueNm()); }
    @Test void gasket() { var g = new Gasket(spec,2,0.5); g.compress(0.5); assertEquals(1.5,g.effectiveThicknessMm()); assertThrows(IllegalArgumentException.class, () -> g.compress(0.6)); }
    @Test void typedBlueprint() { var b = new PartBlueprint<>(PartType.Bolt,Bolt.class,() -> new Bolt(spec,10,1.5,50,40)); var a = ManufacturedPart.from(b); var c = ManufacturedPart.from(b); assertEquals(PartType.Bolt,a.type()); assertNotEquals(a.component().id(),c.component().id()); }
}