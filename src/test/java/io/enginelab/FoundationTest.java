package io.enginelab;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class FoundationTest {
    private final Specification spec = new Specification("Test fixture", Material.STEEL, 1);
    @Test void allCatalogTypesInstantiate() {
        for (var type : PartType.values()) {
            var a = (CatalogPart) PartFactory.create(type, spec);
            var b = PartFactory.create(type, spec);
            assertEquals(type, a.type()); assertNotEquals(a.id(), b.id());
            assertEquals(spec, a.specification()); assertTrue(a.operational());
        }
    }
    @Test void snapshotIsIndependent() {
        var p = new Piston(86); var snapshot = ComponentSnapshot.of(p);
        p.accumulateWear(80); p.measureTemperature(90);
        assertEquals(Condition.SERVICEABLE, snapshot.condition());
        assertEquals(Condition.WORN, p.condition()); assertEquals(20.0, snapshot.temperatureC());
        p.accumulateWear(20); assertEquals(Condition.FAILED, p.condition());
    }
    @Test void invalidTemperature() {
        var p = new Piston(86);
        assertThrows(IllegalArgumentException.class, () -> p.measureTemperature(-274));
        assertThrows(IllegalArgumentException.class, () -> p.measureTemperature(Double.NaN));
    }
    @Test void motor() {
        var m = new ElectricMotor(spec);
        assertThrows(IllegalStateException.class, () -> m.rotate(1));
        m.switchOn(); m.rotate(90); assertEquals(90.0, m.angle());
        m.accumulateWear(100); assertFalse(m.isOn()); m.switchOff();
    }
    @Test void rod() {
        var r = new ConnectingRod(spec, 140); r.applyForce(-100); assertEquals(-100.0,r.axialForceN());
        assertThrows(IllegalArgumentException.class, () -> r.applyForce(Double.NaN));
    }
    @Test void filterCapacity() {
        var f = new Filter(spec, 10); assertEquals(8.0,f.capture(8)); assertEquals(2.0,f.capture(8)); assertEquals(1.0,f.loading());
    }
    @Test void factoryReference() {
        assertInstanceOf(Piston.class, PartFactory.reference(PartType.Piston));
        assertThrows(IllegalArgumentException.class, () -> PartFactory.reference(PartType.Bolt));
    }
}