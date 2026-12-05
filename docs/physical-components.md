# Individual physical components
All values use explicit units in method names. These are educational idealizations, not manufacturer specifications.

| Type | Behavior | OOP lesson |
|---|---|---|
| Spring | Hooke's law, bounded travel | Encapsulation |
| Shaft / Gear / Camshaft | Angular position, tooth ratio, ideal lift | Inheritance |
| Bearing | Load rating and lubrication | Interface |
| Seal | Pressure rating | Invariants |
| Pump | Ideal displacement flow | Switchable polymorphism |
| Sensor<T> | Validated optional reading | Generics and template method |
| PressureSensor / TemperatureSensor | Range validation | Specialization |
| PistonRing | Nominal gap | Immutable geometry |

## Exercise
Instantiate a Gear with 20 teeth and another with 40. Compute their ratio without coupling their rotation yet. Instantiate a Pump with 10 mL/rev and calculate its ideal flow at 1000 rpm. Compare PressureSensor and TemperatureSensor through Sensor<Double>.

## Release gate
Before 0.2.0: run mvn clean verify with JDK 25 locally, review catalog-to-specialized-model mappings, verify documentation and boundary tests. No GitHub Actions.
