package de.hbrs.parkhaus.Multiton;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ClientCategory {

    private static final Map<String, ClientCategory> types;

    private final String name;

    private final double priceFactor;

    static {
        types = new ConcurrentHashMap<>();
        types.put("Frau", new ClientCategory("Frau", 1.0));
        types.put("Mann", new ClientCategory("Mann", 1.5));
        types.put("Family", new ClientCategory("Family", 2.0));
        types.put("Any", new ClientCategory("Any", 0.3));
        types.put("Business", new ClientCategory("Business", 0.8));
    }

    private ClientCategory(String name, double priceFactor) {
        this.name = name;
        this.priceFactor = priceFactor;
    }

    public static ClientCategory getInstance(String name) {
        return types.get(name);
    }

    public double priceFactor(){
        return priceFactor;
    }

    public String getName() {
        return name;
    }
}

