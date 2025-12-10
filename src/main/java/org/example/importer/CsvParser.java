package org.example.importer;

import org.example.model.HubOperation;
import org.example.model.TransportChainElement;
import org.example.model.TransportOperation;


public class CsvParser {

    public TransportChainElement parse(String[] parts) {
        String type = parts[0].toUpperCase();

        if ("TO".equals(type)) {
            return parseTransportOperation(parts);
        } else if ("HO".equals(type)) {
            return parseHubOperation(parts);
        }
        return null;
    }

    private TransportOperation parseTransportOperation(String[] parts) {
        double distance = Double.parseDouble(parts[1]);
        double load = Double.parseDouble(parts[2]);
        String vehicleType = parts[3];

        String fuelType = parts[4];
        double loadFactor = Double.parseDouble(parts[5]);
        double emptyReturn = Double.parseDouble(parts[6]);

        return new TransportOperation(distance, load, vehicleType, fuelType, loadFactor, emptyReturn);
    }

    private HubOperation parseHubOperation(String[] parts) {
        String typeName = parts[1];
        double energy = Double.parseDouble(parts[2]);
        double factor = Double.parseDouble(parts[3]);

        return new HubOperation(typeName, energy, factor);
    }
}