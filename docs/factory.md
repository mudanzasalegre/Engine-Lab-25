# Factory configuration
create(type, specification) always produces a generic catalog instance.
reference(type) creates one of six specialized reference parts with fixed nominal examples.
configured(type, configuration) uses explicit inputs for supported families; other types remain generic.

| Family | primary | secondary | count |
|---|---|---|---|
| ConnectingRod | length mm | unused | unused |
| Spring | stiffness N/mm | travel mm | unused |
| Shaft, auxiliary motor | unused | unused | unused |
| Gear | unused | unused | teeth |
| Bearing | rated load N | unused | unused |
| Seal | rated pressure bar | unused | unused |
| Pump | displacement mL/rev | unused | unused |
| Filter | capacity g | unused | unused |
| Camshaft | lift mm | unused | unused |
| Ring | gap mm | unused | unused |
| PressureSensor | max bar | unused | unused |
| TemperatureSensor | min C | max C | unused |

Unused fields may be zero. These are idealized models, not validated manufacturer data. Pressure sensors currently accept nonnegative pressure only. Configuration is a transitional teaching API; type-specific constructors remain preferable for compile-time clarity.
