package org.example.importer;

import org.example.importer.CsvParser;
import org.example.importer.CsvValidator;
import org.example.model.TransportChain;
import org.example.model.TransportChainElement;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CsvTransportChainImporter {

    private final CsvValidator validator;
    private final CsvParser parser;

    public CsvTransportChainImporter() {

        this.validator = new CsvValidator();
        this.parser = new CsvParser();
    }

    public TransportChain importChain(String filePath) throws IOException {
        TransportChain chain = new TransportChain();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");

                for (int i = 0; i < parts.length; i++) {
                    parts[i] = parts[i].trim();
                }

                validator.validate(parts);
                TransportChainElement element = parser.parse(parts);
                chain.addElement(element);
            }
        }
        return chain;
    }
}
