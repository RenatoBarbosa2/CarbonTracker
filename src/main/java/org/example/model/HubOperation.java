package org.example.model;

public class HubOperation extends TransportChainElement {
    private final String typeName; // Tipo específico do Hub (ex: PORTO, Eletricidade)
    private final double energyConsumption; // Consumo energético
    private final double emissionFactor; // Fator de emissão associado

    public HubOperation(String typeName, double energyConsumption, double emissionFactor) {
        super("HO"); // tipo genérico da cadeia
        if (typeName == null || typeName.trim().isEmpty()) {
            throw new IllegalArgumentException("O tipo de Hub não pode ser vazio.");
        }
        if (energyConsumption < 0) {
            throw new IllegalArgumentException("O consumo de energia não pode ser negativo.");
        }
        if (emissionFactor < 0) {
            throw new IllegalArgumentException("O fator de emissão não pode ser negativo.");
        }
        this.typeName = typeName;
        this.energyConsumption = energyConsumption;
        this.emissionFactor = emissionFactor;
    }

    // Tipo específico do Hub (PORTO, Eletricidade, etc.)
    public String getTypeName() {
        return typeName;
    }

    public double getEnergyConsumption() {
        return energyConsumption;
    }

    public double getEmissionFactor() {
        return emissionFactor;
    }
}