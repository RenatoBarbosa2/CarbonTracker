package org.example.model;

public class EmissionCalculator {

    public double calculateLinearEmission(double consumption, double factor) {
        if (factor < 0) {
            throw new IllegalArgumentException("O fator de emissao nao pode ser negativo.");
        }
        return consumption * factor;
    }

    public double sumEmissions(double ttw, double wtt) {
        return ttw + wtt;
    }

    public double calculateActivity(double distance, double load) {
        if (distance < 0) {
            throw new IllegalArgumentException("A distância nao pode ser negativa.");
        }
        if (load < 0) {
            throw new IllegalArgumentException("A carga nao pode ser negativa.");
        }
        return distance * load;
    }

    public double estimateConsumption(double activity, double avgConsumption) {
        if (avgConsumption < 0) {
            throw new IllegalArgumentException("O consumo medio nao pode ser negativo.");
        }
        return activity * avgConsumption;
    }

    public double calculateTotalWTWSecondary(double dist, double load, double avg, double ttwF, double wttF) {
        double activity = calculateActivity(dist, load);
        double consumption = estimateConsumption(activity, avg);

        double ttw = calculateLinearEmission(consumption, ttwF);
        double wtt = calculateLinearEmission(consumption, wttF);

        return sumEmissions(ttw, wtt);
    }

    public double calculateTotalWTWPrimary(double realConsumption, double ttwFactor, double wttFactor) {
        if (realConsumption < 0) {
            throw new IllegalArgumentException("O consumo real nao pode ser negativo.");
        }

        double ttw = calculateLinearEmission(realConsumption, ttwFactor);
        double wtt = calculateLinearEmission(realConsumption, wttFactor);

        return sumEmissions(ttw, wtt);
    }

    public double calculateWithPriority(Double realConsumption,
            double dist, double load, double avg,
            double ttwF, double wttF) {

        if (realConsumption != null) {
            return calculateTotalWTWPrimary(realConsumption, ttwF, wttF);
        } else {
            return calculateTotalWTWSecondary(dist, load, avg, ttwF, wttF);
        }
    }

    public double calculateHubEmissions(double energyConsumption, double emissionFactor) {
        if (energyConsumption < 0) {
            throw new IllegalArgumentException("O consumo de energia nao pode ser negativo.");
        }
        return calculateLinearEmission(energyConsumption, emissionFactor);
    }
}