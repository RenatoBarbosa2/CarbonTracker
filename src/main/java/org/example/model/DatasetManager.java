package org.example.model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class DatasetManager {

    // Repository in memory (ID -> Object)
    private Map<String, EmissionFactor> factorRepository = new HashMap<>();
    private Map<String, Double> consumptionRepository = new HashMap<>();

    /**
     * Adds or updates an emission factor.
     */
    public boolean addEmissionFactor(String id, double ttw, double wtt) {
        try {
            EmissionFactor newFactor = new EmissionFactor(id, ttw, wtt);
            factorRepository.put(id, newFactor);
            return true;
        } catch (IllegalArgumentException e) {
            throw e; 
        }
    }

    public Optional<EmissionFactor> getEmissionFactor(String id) {
        return Optional.ofNullable(factorRepository.get(id));
    }

    /**
     * Adds an average consumption for a vehicle type.
     */
    public boolean addAverageConsumption(String id, double consumption) {
        if (consumption < 0) {
            throw new IllegalArgumentException("Consumption cannot be negative.");
        }
        consumptionRepository.put(id, consumption);
        return true;
    }

    public Optional<Double> getAverageConsumption(String id) {
        return Optional.ofNullable(consumptionRepository.get(id));
    }

    /**
     * Imports data from CSV.
     */
    public int importDataFromCSV(String filePath) {
        int recordsLoaded = 0;
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty() || line.startsWith("#") || line.startsWith("Tipo")) continue;

                String[] data = line.split(",");
                
                try {
                    String type = data[0].trim();
                    String id = data[1].trim();

                    if (type.equalsIgnoreCase("FATOR")) {
                        double ttw = Double.parseDouble(data[2].trim());
                        double wtt = Double.parseDouble(data[3].trim());
                        if (addEmissionFactor(id, ttw, wtt)) {
                            recordsLoaded++;
                        }
                    } else if (type.equalsIgnoreCase("CONSUMO")) {
                        double consumption = Double.parseDouble(data[2].trim());
                        if (consumption == 0.0) continue; 
                        
                        if (addAverageConsumption(id, consumption)) {
                            recordsLoaded++;
                        }
                    }
                } catch (Exception e) {
                    // Ignore malformed lines
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return -1;
        }
        
        return recordsLoaded;
    }
}