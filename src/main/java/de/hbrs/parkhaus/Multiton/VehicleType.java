package de.hbrs.parkhaus.Multiton;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class VehicleType {

    private static final Map<String, VehicleType> types;

    private final String name;

    private final double priceFactor;

    static {
        types = new ConcurrentHashMap<>();
        types.put("PKW", new VehicleType("PKW", 1.0));
        types.put("Pickup", new VehicleType("Pickup", 1.5));
        types.put("SUV", new VehicleType("SUV", 2.0));
        types.put("Zweirad", new VehicleType("Zweirad", 0.3));
        types.put("Trike", new VehicleType("Trike", 0.8));
        types.put("Quad", new VehicleType("Quad", 0.5));
    }

    private VehicleType(String name, double priceFactor) {
        this.name = name;
        this.priceFactor = priceFactor;
    }

    public static VehicleType getInstance(String name) {
        return types.get(name);
    }

    public double priceFactor(){
        return priceFactor;
    }

    public String getName() {
        return name;
    }
}