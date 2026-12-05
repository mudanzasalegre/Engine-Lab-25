package io.enginelab;

public final class FuelInjector extends Component {
    private double totalMg;
    public FuelInjector() { super(new Specification("Fuel injector", Material.STEEL, 0.08)); }
    public void inject(double mg) {
        requireOperational();
        if (!Double.isFinite(mg) || mg <= 0 || !Double.isFinite(totalMg + mg))
            throw new IllegalArgumentException("Invalid fuel mass");
        totalMg += mg;
    }
    public double totalMg() { return totalMg; }
    @Override public String function() { return "Meter fuel"; }
}
