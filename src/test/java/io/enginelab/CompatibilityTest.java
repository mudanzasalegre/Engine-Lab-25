package io.enginelab;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class CompatibilityTest {
    @Test void rejectsWrongModel() {
        assertThrows(IllegalArgumentException.class, () -> new ManufacturedPart<>(PartType.Bolt,new Piston(86)));
        assertThrows(IllegalArgumentException.class, () -> new PartBlueprint<>(PartType.Bolt,Piston.class,() -> new Piston(86)));
    }
    @Test void rejectsWrongGenericType() {
        var spec = new Specification("Fixture",Material.STEEL,1);
        assertThrows(IllegalArgumentException.class, () -> new ManufacturedPart<>(PartType.Bolt,new CatalogPart(PartType.Nut,spec)));
    }
    @Test void permitsEveryGenericType() {
        var spec = new Specification("Fixture",Material.STEEL,1);
        for (var type : PartType.values()) assertDoesNotThrow(() -> new ManufacturedPart<>(type,PartFactory.create(type,spec)));
    }
}
