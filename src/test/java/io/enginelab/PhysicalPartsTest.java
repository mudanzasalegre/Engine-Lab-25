package io.enginelab;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PhysicalPartsTest {
    private final Specification spec = new Specification("Fixture", Material.STEEL, 1);
    @Test void spring() { var s = new Spring(spec, 20, 10); s.compress(5); assertEquals(100.0,s.forceN()); assertThrows(IllegalArgumentException.class, () -> s.compress(11)); }
    @Test void gear() { var g = new Gear(spec, 20); assertEquals(2.0,g.ratioTo(new Gear(spec,40))); g.rotate(-90); assertEquals(270.0,g.angle()); }
    @Test void bearing() { var b = new Bearing(spec,100); b.lubricate(2); assertEquals(2.0,b.oilPressureBar()); assertTrue(b.supports(100)); assertFalse(b.supports(101)); }
    @Test void seal() { var s = new Seal(spec,3); assertTrue(s.holds(3)); assertFalse(s.holds(4)); s.accumulateWear(100); assertFalse(s.holds(1)); }
    @Test void pump() { var p = new Pump(spec,10); assertEquals(0.0,p.idealFlowLitresPerMinute(1000)); p.switchOn(); assertEquals(10.0,p.idealFlowLitresPerMinute(1000)); p.accumulateWear(100); assertFalse(p.isOn()); }
    @Test void pressure() { var s = new PressureSensor(spec,10); assertTrue(s.reading().isEmpty()); s.sample(3.0); assertEquals(3.0,s.reading().orElseThrow().doubleValue()); assertThrows(IllegalArgumentException.class, () -> s.sample(11.0)); }
    @Test void temperature() { var s = new TemperatureSensor(spec,-40,150); s.sample(90.0); assertThrows(IllegalArgumentException.class, () -> s.sample(Double.NaN)); }
    @Test void cam() { var c = new Camshaft(spec,10); assertEquals(10.0,c.idealLiftMm()); c.rotate(180); assertEquals(0.0,c.idealLiftMm(),1e-9); }
    @Test void ring() { assertThrows(IllegalArgumentException.class, () -> new PistonRing(spec,0)); assertEquals(0.3,new PistonRing(spec,0.3).nominalGapMm()); }
    @Test void shaft() { var s = new Shaft(spec); s.rotate(720); assertEquals(0.0,s.angle()); assertThrows(IllegalArgumentException.class, () -> s.rotate(Double.NaN)); }
}