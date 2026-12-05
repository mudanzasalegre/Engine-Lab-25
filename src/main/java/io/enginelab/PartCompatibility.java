package io.enginelab;
import java.util.Objects;
/** Central catalog/model compatibility policy. Generic fallback is explicit. */
public final class PartCompatibility {
    private PartCompatibility() {}
    public static boolean accepts(PartType type, Class<? extends Component> model) {
        Objects.requireNonNull(type); Objects.requireNonNull(model);
        if (model == CatalogPart.class) return true;
        Class<? extends Component> expected = switch (type) {
            case Piston -> Piston.class;
            case Crankshaft -> Crankshaft.class;
            case IntakeValve -> IntakeValve.class;
            case ExhaustValve -> ExhaustValve.class;
            case SparkPlug -> SparkPlug.class;
            case FuelInjector -> FuelInjector.class;
            case Cylinder -> Cylinder.class;
            case EngineBlock -> EngineBlock.class;
            case CylinderHead -> CylinderHead.class;
            case Bolt, MainBearingBolt, ConnectingRodBolt, CylinderHeadBolt -> Bolt.class;
            case Gasket, HeadGasket, ValveCoverGasket, TimingCoverGasket, IntakeManifoldGasket, ExhaustManifoldGasket, OilPanGasket -> Gasket.class;
            case ConnectingRod -> ConnectingRod.class;
            case Spring, ValveSpring -> Spring.class;
            case Shaft, TurboShaft -> Shaft.class;
            case Gear, OilPumpGear, CrankshaftSprocket, CamshaftSprocket -> Gear.class;
            case Bearing, MainBearing, RodBearing, TurboBearing, CamshaftBearing, ThrustBearing -> Bearing.class;
            case Seal, ORing, InjectorSeal, ValveStemSeal, FrontCrankshaftSeal, RearCrankshaftSeal -> Seal.class;
            case OilPump, CoolantPump, LowPressureFuelPump, HighPressureFuelPump -> Pump.class;
            case Filter, AirFilter, OilFilter, FuelFilter -> Filter.class;
            case IntakeCamshaft, ExhaustCamshaft -> Camshaft.class;
            case CompressionRing, OilControlRing -> PistonRing.class;
            case FanMotor, StarterMotor -> ElectricMotor.class;
            case MapSensor, FuelPressureSensor, BoostPressureSensor, OilPressureSensor, DifferentialPressureSensor, FuelTankPressureSensor -> PressureSensor.class;
            case CoolantTemperatureSensor, OilTemperatureSensor, ExhaustTemperatureSensor, IntakeAirTemperatureSensor -> TemperatureSensor.class;
            default -> CatalogPart.class;
        };
        return expected == model;
    }
    public static void require(PartType type, Component part) {
        Objects.requireNonNull(part);
        if (!accepts(type, part.getClass()) || (part instanceof CatalogPart generic && generic.type() != type))
            throw new IllegalArgumentException("Catalog/model mismatch");
    }
}
