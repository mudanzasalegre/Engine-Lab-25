# Geometry and typed manufacturing
CylinderGeometry is an immutable value object. Tolerance describes inclusive nominal dimensional limits. EngineBlock and CylinderHead describe structural designs, not assembled parts. Bolt and Gasket expose bounded nominal operations; they are not engineering torque or sealing calculators.

```java
var geometry = new CylinderGeometry(86, 86);
var block = new EngineBlock(new Specification("Block", Material.ALUMINIUM, 30), 4, geometry);
System.out.println(block.displacementCc());
var recipe = new PartBlueprint<>(PartType.Cylinder, Cylinder.class,
    () -> new Cylinder(new Specification("Cylinder", Material.CAST_IRON, 1),
        geometry, new Tolerance(86, -0.01, 0.01)));
ManufacturedPart<Cylinder> part = ManufacturedPart.from(recipe);
```

PartBlueprint offers a typed alternative to positional PartConfiguration. PartCompatibility validates the catalog/model pairing, including generic catalog identity. The caller must supply a fresh instance per invocation. All dimensions and masses are nominal teaching examples. No actual fit or assembly is implied.
