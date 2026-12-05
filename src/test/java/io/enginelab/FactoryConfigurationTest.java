package io.enginelab;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class FactoryConfigurationTest {
    private final Specification spec = new Specification("Fixture", Material.STEEL, 1);
    @Test void specializedMappings() {
        var config = new PartConfiguration(spec,10,20,30);
        assertInstanceOf(Pump.class,PartFactory.configured(PartType.OilPump,config));
        assertInstanceOf(Gear.class,PartFactory.configured(PartType.OilPumpGear,config));
        assertInstanceOf(TemperatureSensor.class,PartFactory.configured(PartType.OilTemperatureSensor,config));
        assertInstanceOf(Spring.class,PartFactory.configured(PartType.ValveSpring,config));
        assertInstanceOf(CatalogPart.class,PartFactory.configured(PartType.Bolt,config));
    }
    @Test void invalidConfiguration() {
        assertThrows(IllegalArgumentException.class, () -> PartFactory.configured(PartType.Gear,new PartConfiguration(spec,0,0,2)));
        assertThrows(IllegalArgumentException.class, () -> new PartConfiguration(spec,Double.NaN,0,0));
    }
}