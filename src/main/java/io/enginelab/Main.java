package io.enginelab;

import java.util.List;
public final class Main {
    private Main() {}
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--catalog")) {
            for (var type : PartType.values()) System.out.println(type.system() + ": " + type);
            return;
        }
        var piston = new Piston(86);
        var crankshaft = new Crankshaft();
        var valve = new IntakeValve();
        var plug = new SparkPlug();
        var injector = new FuelInjector();
        piston.moveTo(43);
        crankshaft.rotate(90);
        valve.open();
        plug.fire();
        injector.inject(10);
        List<Component> parts = List.of(piston, crankshaft, valve, new ExhaustValve(), plug, injector);
        for (var part : parts) System.out.println(part + " — " + part.function());
        System.out.println("Catalog types: " + PartType.values().length);
    }
}
