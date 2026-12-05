# EngineLab 25 — 0.1.0
Laboratorio didáctico de POO con Java 25 LTS. Motor de referencia: gasolina, cuatro cilindros, DOHC, 16 válvulas, turbo.

## Ejecutar
Requiere JDK 25 y Maven 3.9+.
```sh
mvn clean verify
java -jar target/engine-lab-25-0.1.0.jar
java -jar target/engine-lab-25-0.1.0.jar --catalog
```
## Alcance
211 tipos de piezas en 16 familias; seis clases concretas con comportamiento especializado (pistón, cigüeñal, dos válvulas, bujía e inyector). CatalogPart permite representar otras piezas con especificaciones explícitas. El catálogo incluye alternativas, no constituye una lista de montaje. Las masas y operaciones son didácticas; no simulan física real.
## Aprendizaje
- Component: abstracción, identidad UUID, encapsulación e invariantes.
- MechanicalPart y Valve: herencia; IntakeValve y ExhaustValve: polimorfismo.
- Rotatable: interfaz de capacidad.
- Specification: record inmutable; Material y PartType: enumeraciones.
- Main: objetos y colecciones polimórficas.
- ComponentTest: pruebas de límites, estados e identidad.
## Roadmap
0.2.0 ensamblaje; 0.3.0 cuatro tiempos; 0.4.0 subsistemas; 0.5.0 sensores; 0.6.0 ECU; 0.7.0 física; 0.8.0 averías; 0.9.0 concurrencia; 1.0.0 simulador integral.
