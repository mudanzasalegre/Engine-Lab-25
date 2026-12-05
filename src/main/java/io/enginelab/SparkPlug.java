package io.enginelab;

public final class SparkPlug extends Component {
    private long sparks;
    public SparkPlug() { super(new Specification("Spark plug", Material.COMPOSITE, 0.05)); }
    public void fire() { requireOperational(); sparks = Math.incrementExact(sparks); }
    public long sparks() { return sparks; }
    @Override public String function() { return "Ignite air-fuel mixture"; }
}
