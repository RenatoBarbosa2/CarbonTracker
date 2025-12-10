package org.example.model;

public class TransportOperation extends TransportChainElement {
    private final double distance; // km
    private final double load; // toneladas
    private final String vehicleType;
    private final String fuelType;
    private final double loadFactor;
    private final double emptyReturn;

    public TransportOperation(double distance, double load, String vehicleType, String fuelType, double loadFactor, double emptyReturn) {
        super("TO"); // tipo genérico da cadeia
        if (distance < 0)
            throw new IllegalArgumentException("Distância não pode ser negativa.");
        if (load < 0)
            throw new IllegalArgumentException("Carga não pode ser negativa.");
        if(loadFactor < 0 || loadFactor > 1.0)
            throw new IllegalArgumentException("Fator de carga tem de estar entre 0 e 1.");
        if(emptyReturn < 0 || emptyReturn > 1.0)
            throw new IllegalArgumentException("Fator de carga tem de estar entre 0 e 1.");
        this.distance = distance;
        this.load = load;
        this.vehicleType = vehicleType;
        this.fuelType = fuelType;
        this.loadFactor = loadFactor;
        this.emptyReturn = emptyReturn;
    }

    // devolve "TO"
    @Override
    public String getType() {
        return "TO";
    }

    public double getDistance() {
        return distance;
    }

    public double getLoad() {
        return load;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public String getFuelType() {
        return fuelType;
    }
    public double getLoadFactor() {
        return loadFactor;
    }
    public double getEmptyReturn() {
        return emptyReturn;
    }

}