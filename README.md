# EngineLab 25 — 0.1.0
Laboratorio didáctico de POO con Java 25 LTS. Motor de referencia: gasolina, cuatro cilindros, DOHC, 16 válvulas, turbo.

## Validación exclusivamente local
Requiere JDK 25 y Maven 3.9+. No hay workflows de GitHub Actions.
```sh
mvn clean verify
java -jar target/engine-lab-25-0.1.0.jar
java -jar target/engine-lab-25-0.1.0.jar --catalog
```
## Dominio
211 tipos de piezas en 16 familias. Todos pueden instanciarse mediante PartFactory.create con especificaciones explícitas. Seis tipos tienen una configuración de referencia mediante PartFactory.reference; también existen modelos especializados de biela, filtro y motor eléctrico auxiliar. Las propiedades nominales de ejemplo no son datos certificados. No se inventan masas para las piezas genéricas.
## Aprendizaje
Component: identidad, encapsulación, estado y desgaste. Specification y ComponentSnapshot: records inmutables. MechanicalPart y Valve: herencia. Rotatable, LinearMotion y Switchable: interfaces. PartFactory: creación de instancias. Main: colecciones polimórficas.
## Ejercicio
Crear dos pistones, comprobar sus UUID distintos, mover uno, capturar un snapshot y comprobar que el otro no cambia. Crear una pieza genérica con PartFactory.create(PartType.Bolt, new Specification("Bolt", Material.STEEL, 0.02)).
## Límites
Modelo individual, sin ensamblaje ni simulación termodinámica. Temperatura observada, no calculada. Las piezas genéricas no tienen comportamiento especializado. Validación con JDK 25 pendiente hasta ejecutar Maven localmente.
## Roadmap
0.2.0 ensamblaje; 0.3.0 cuatro tiempos; 0.4.0 subsistemas; 0.5.0 sensores; 0.6.0 ECU; 0.7.0 física; 0.8.0 averías; 0.9.0 concurrencia; 1.0.0 simulador integral.
