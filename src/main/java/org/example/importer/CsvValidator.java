package org.example.importer;


public class CsvValidator {

    public void validate(String[] parts) {
        if (parts == null || parts.length == 0) {
            throw new IllegalArgumentException("Linha inválida ou vazia.");
        }

        String type = parts[0].toUpperCase();

        if ("TO".equals(type)) {
            validateTransportOperation(parts);
        } else if ("HO".equals(type)) {
            validateHubOperation(parts);
        } else {
            throw new IllegalArgumentException("Tipo de elemento desconhecido: " + type);
        }
    }

    private void validateTransportOperation(String[] parts) {

        if (parts.length < 7) {
            throw new IllegalArgumentException("Formato inválido para TO. Esperado 7 colunas (incluindo Combustível e Fatores).");
        }
        try {
            double dist = Double.parseDouble(parts[1]);
            double load = Double.parseDouble(parts[2]);
            double loadFactor = Double.parseDouble(parts[5]);
            double emptyReturn = Double.parseDouble(parts[6]);

            if (dist < 0 || load < 0) throw new NumberFormatException("Valores negativos não permitidos.");
            if (loadFactor < 0 || loadFactor > 1.0) throw new NumberFormatException("Fator de Carga deve ser entre 0 e 1.");
            if (emptyReturn < 0 || emptyReturn > 1.0) throw new NumberFormatException("Retorno Vazio deve ser entre 0 e 1.");

        } catch (NumberFormatException e) {
            throw new NumberFormatException("Erro nos valores numéricos de TO: " + e.getMessage());
        }
    }

    private void validateHubOperation(String[] parts) {
        if (parts.length < 4) {
            throw new IllegalArgumentException("Formato inválido para HO. Esperado 4 colunas.");
        }
        try {
            double energy = Double.parseDouble(parts[2]);
            double factor = Double.parseDouble(parts[3]);

            if (energy < 0 || factor < 0) throw new NumberFormatException("Valores negativos não permitidos.");

        } catch (NumberFormatException e) {
            throw new NumberFormatException("Erro nos valores numéricos de HO: " + e.getMessage());
        }
    }
}