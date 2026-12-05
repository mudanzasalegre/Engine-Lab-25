package io.enginelab;

import java.util.Objects;
public final class PartFactory {
    private PartFactory() {}
    public static Component create(PartType type, Specification specification) {
        return new CatalogPart(Objects.requireNonNull(type), Objects.requireNonNull(specification));
    }
    /** Primary and secondary units depend on the selected type; see docs/factory.md. */
    public static Component configured(PartType type, PartConfiguration config) {
        Objects.requireNonNull(config);
        var s = config.specification(); double a = config.primary(), b = config.secondary();
        return switch (Objects.requireNonNull(type)) {
            case ConnectingRod -> new ConnectingRod(s,a);
            case Spring, ValveSpring -> new Spring(s,a,b);
            case Shaft, TurboShaft -> new Shaft(s);
            case Gear, OilPumpGear, CrankshaftSprocket, CamshaftSprocket -> new Gear(s,config.count());
            case Bearing, MainBearing, RodBearing, TurboBearing, CamshaftBearing, ThrustBearing -> new Bearing(s,a);
            case Seal, ORing, InjectorSeal, ValveStemSeal, FrontCrankshaftSeal, RearCrankshaftSeal -> new Seal(s,a);
            case OilPump, CoolantPump, LowPressureFuelPump, HighPressureFuelPump -> new Pump(s,a);
            case Filter, AirFilter, OilFilter, FuelFilter -> new Filter(s,a);
            case IntakeCamshaft, ExhaustCamshaft -> new Camshaft(s,a);
            case CompressionRing, OilControlRing -> new PistonRing(s,a);
            case FanMotor, StarterMotor -> new ElectricMotor(s);
            case MapSensor, FuelPressureSensor, BoostPressureSensor, OilPressureSensor, DifferentialPressureSensor, FuelTankPressureSensor -> new PressureSensor(s,a);
            case CoolantTemperatureSensor, OilTemperatureSensor, ExhaustTemperatureSensor, IntakeAirTemperatureSensor -> new TemperatureSensor(s,a,b);
            default -> create(type,s);
        };
    }
    public static Component reference(PartType type) {
        return switch (Objects.requireNonNull(type)) {
            case Piston -> new Piston(86);
            case Crankshaft -> new Crankshaft();
            case IntakeValve -> new IntakeValve();
            case ExhaustValve -> new ExhaustValve();
            case SparkPlug -> new SparkPlug();
            case FuelInjector -> new FuelInjector();
            default -> throw new IllegalArgumentException("Supply an explicit specification for " + type);
        };
    }
}
