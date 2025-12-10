package org.example.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HubOperationTest {

    @Test
    @DisplayName("TC_06: Excecao para Consumo Negativo em Hub")
    void shouldThrowExceptionForNegativeConsumption() {
        assertThrows(IllegalArgumentException.class, () -> {
            new HubOperation("PORTO", -100.0, 0.25);
        });
    }

    @Test
    @DisplayName("TC_06_B: Excecao para Fator de Emissao Negativo em Hub")
    void shouldThrowExceptionForNegativeEmissionFactor() {
        assertThrows(IllegalArgumentException.class, () -> {
            new HubOperation("PORTO", 100.0, -0.5);
        });
    }

    @Test
    @DisplayName("TC_27: Validar atribuicao correta do Tipo de Hub")
    void shouldStoreHubTypeCorrectly() {
        String expectedType = "PORTO";
        double energy = 1000.0;
        double factor = 0.25;

        HubOperation hub = new HubOperation(expectedType, energy, factor);

        // Tipo específico do Hub
        assertEquals("PORTO", hub.getTypeName(), "O tipo deve ser guardado corretamente");

        // Consumo e fator
        assertEquals(1000.0, hub.getEnergyConsumption(), 0.01);
        assertEquals(0.25, hub.getEmissionFactor(), 0.01);

        // Tipo genérico da cadeia
        assertEquals("HO", hub.getType(), "Deve ser classificado como elemento HO");
    }

    @Test
    @DisplayName("TC_27_B: Excecao se Tipo de Hub for vazio")
    void shouldThrowExceptionForEmptyType() {
        assertThrows(IllegalArgumentException.class, () -> {
            new HubOperation("", 1000.0, 0.25);
        });
    }
}