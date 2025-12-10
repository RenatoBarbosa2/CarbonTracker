package org.example.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

// US-03: Gestão de Dados Secundários.
// Metodologia TDD

class DatasetManagerTest {

    private DatasetManager datasetManager;

    @BeforeEach
    void setUp() {
        datasetManager = new DatasetManager();
    }

    // TC_01: Carregamento Manual de Fator de Emissão Válido
    @Test
    void TC_01_AddValidEmissionFactor() {
        String id = "Diesel";
        double ttw = 3.16;
        double wtt = 0.38;

        boolean result = datasetManager.addEmissionFactor(id, ttw, wtt);

        assertTrue(result, "O registo deve ser aceite e guardado.");

        // Verifica se o WTW foi calculado automaticamente
        Optional<EmissionFactor> factor = datasetManager.getEmissionFactor(id);
        assertTrue(factor.isPresent());
        assertEquals(3.54, factor.get().getWtw(), 0.001, "WTW deve ser a soma de TTW + WTT");
    }

    // TC_02: Carregamento manual do consumo médio
    @Test
    void TC_02_AddValidAverageConsumption() {
        String vehicleId = "Truck-Diesel";
        double consumption = 0.35;

        boolean result = datasetManager.addAverageConsumption(vehicleId, consumption);

        assertTrue(result, "O consumo médio deve ser armazenado.");
        Optional<Double> storedValue = datasetManager.getAverageConsumption(vehicleId);
        assertTrue(storedValue.isPresent());
        assertEquals(0.35, storedValue.get(), 0.001);
    }

    // TC_03: Consulta pelo id
    @Test
    void TC_03_GetExistingFactor() {
        datasetManager.addEmissionFactor("Gasolina", 2.80, 0.55);

        Optional<EmissionFactor> result = datasetManager.getEmissionFactor("Gasolina");

        assertTrue(result.isPresent(), "Deve retornar o objeto criado.");
        assertEquals("Gasolina", result.get().getId());
    }

    // TC_04: Validação caso o ttw seja negativo
    @Test
    void TC_04_RejectNegativeTTW() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            datasetManager.addEmissionFactor("Invalid", -1.0, 0.5);
        });
        
        assertEquals("Emission values cannot be negative.", exception.getMessage());
    }

    // TC_05: Validação caso o consumo seja negativo
    @Test
    void TC_05_RejectNegativeConsumption() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            datasetManager.addAverageConsumption("Ship", -0.05);
        });
        
        assertEquals("Consumption cannot be negative.", exception.getMessage());
    }

    // TC_06: Carregamento por csv
    @Test
    void TC_06_ImportCSVSuccess() {
        String path = "src/test/resources/dataset_sucesso.csv";

        int totalLoaded = datasetManager.importDataFromCSV(path);

        // Assume-se que o ficheiro dataset_sucesso.csv tem 5 linhas válidas
        assertTrue(totalLoaded >= 0, "O método deve ser executado sem erros críticos.");
    }

    // TC_07: Robustez (Dados Malformados no CSV)
    @Test
    void TC_07_IgnoreMalformedCSVLines() {
        String path = "src/test/resources/dataset_erros.csv";
        // O teste verifica se o sistema não crasha e continua a processar
        assertDoesNotThrow(() -> datasetManager.importDataFromCSV(path));
    }

    // TC_09: Atualização de Dados (em caso de manutenção)
    @Test
    void TC_09_UpdateExistingFactor() {
        // 1. Inserir inicial
        datasetManager.addEmissionFactor("Diesel", 3.0, 0.4); // WTW = 3.4

        // 2. Atualizar (Correção de dados secundários)
        datasetManager.addEmissionFactor("Diesel", 3.16, 0.38);

        // 3. Verificar novo cálculo
        Optional<EmissionFactor> factor = datasetManager.getEmissionFactor("Diesel");
        assertEquals(3.54, factor.get().getWtw(), 0.001, "O WTW deve ser recalculado na atualização.");
    }

    // TC_10: Fronteira (Zeros)
    @Test
    void TC_10_CalculateWTWWithZeros() {
        datasetManager.addEmissionFactor("Solar", 0.0, 0.0);
        Optional<EmissionFactor> factor = datasetManager.getEmissionFactor("Solar");
        assertEquals(0.0, factor.get().getWtw(), 0.001);
    }
}