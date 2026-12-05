package io.enginelab;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class ComponentTest {
    @Test void identity() { assertNotEquals(new Piston(86).id(), new Piston(86).id()); }
    @Test void pistonBounds() { var p = new Piston(86); p.moveTo(86); assertEquals(86.0,p.positionMm()); assertThrows(IllegalArgumentException.class, () -> p.moveTo(87)); assertThrows(IllegalArgumentException.class, () -> p.moveTo(Double.NaN)); }
    @Test void rotation() { var c = new Crankshaft(); c.rotate(-90); assertEquals(270.0,c.angle()); c.rotate(450); assertEquals(0.0,c.angle()); }
    @Test void wear() { var p = new Piston(86); p.accumulateWear(110); assertEquals(100.0,p.wear()); assertFalse(p.operational()); assertThrows(IllegalStateException.class, () -> p.moveTo(1)); }
    @Test void invalidWear() { var p = new Piston(86); assertThrows(IllegalArgumentException.class, () -> p.accumulateWear(-1)); assertThrows(IllegalArgumentException.class, () -> p.accumulateWear(Double.NaN)); }
    @Test void valves() { Valve v = new IntakeValve(); v.open(); assertTrue(v.isOpen()); v.close(); assertFalse(v.isOpen()); assertNotEquals(v.function(),new ExhaustValve().function()); }
    @Test void spark() { var s = new SparkPlug(); s.fire(); assertEquals(1L,s.sparks()); }
    @Test void fuel() { var i = new FuelInjector(); i.inject(10); i.inject(20); assertEquals(30.0,i.totalMg()); assertThrows(IllegalArgumentException.class, () -> i.inject(-1)); }
    @Test void specification() { assertThrows(IllegalArgumentException.class, () -> new Specification("x",Material.STEEL,Double.POSITIVE_INFINITY)); }
    @Test void catalog() { assertTrue(PartType.values().length > 200); }
}