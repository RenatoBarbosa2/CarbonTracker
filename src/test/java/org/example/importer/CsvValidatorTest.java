package org.example.importer;

import org.example.importer.CsvValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CsvValidatorTest {

    private CsvValidator validator;

    @BeforeEach
    void setUp() {
        validator = new CsvValidator();
    }

    @Test
    @DisplayName("TC_VAL_01: Deve validar linha TO completa e correta (7 colunas)")
    void shouldValidateCorrectTOLine() {
        // TO, Dist, Carga, Veiculo, Combustivel, FatorCarga, EmptyReturn
        String[] parts = {"TO", "500.0", "10.0", "Camiao", "Diesel", "0.8", "0.1"};
        assertDoesNotThrow(() -> validator.validate(parts));
    }

    @Test
    @DisplayName("TC_VAL_02: Deve validar linha HO completa e correta (4 colunas)")
    void shouldValidateCorrectHOLine() {
        // HO, Tipo, Energia, FatorEmissao
        String[] parts = {"HO", "Porto", "1000.0", "0.25"};
        assertDoesNotThrow(() -> validator.validate(parts));
    }

    @Test
    @DisplayName("TC_VAL_03: Deve falhar se a linha for nula ou vazia")
    void shouldFailForEmptyParts() {
        assertThrows(IllegalArgumentException.class, () -> validator.validate(new String[]{}));
        assertThrows(IllegalArgumentException.class, () -> validator.validate(null));
    }

    @Test
    @DisplayName("TC_VAL_04: Deve falhar para tipo desconhecido (ex: ALIEN)")
    void shouldFailForUnknownType() {
        String[] parts = {"ALIEN", "100", "100"};
        assertThrows(IllegalArgumentException.class, () -> validator.validate(parts));
    }

    @Test
    @DisplayName("TC_VAL_05: Deve falhar se TO tiver colunas insuficientes (Formato Antigo)")
    void shouldFailForIncompleteTOLine() {
        String[] parts = {"TO", "500.0", "10.0", "Camiao"};
        assertThrows(IllegalArgumentException.class, () -> validator.validate(parts));
    }

    @Test
    @DisplayName("TC_VAL_06: Deve falhar se HO tiver colunas insuficientes")
    void shouldFailForIncompleteHOLine() {
        String[] parts = {"HO", "Porto", "1000.0"}; // Falta o fator
        assertThrows(IllegalArgumentException.class, () -> validator.validate(parts));
    }

    @Test
    @DisplayName("TC_VAL_07: Deve falhar se valores numéricos forem texto")
    void shouldFailForNonNumericValues() {
        String[] parts = {"TO", "cinco", "10.0", "Camiao", "Diesel", "0.8", "0.1"};
        assertThrows(NumberFormatException.class, () -> validator.validate(parts));
    }

    @Test
    @DisplayName("TC_VAL_08: Deve falhar se Distância ou Carga forem negativos")
    void shouldFailForNegativeValues() {
        String[] parts = {"TO", "-500.0", "10.0", "Camiao", "Diesel", "0.8", "0.1"};
        assertThrows(NumberFormatException.class, () -> validator.validate(parts));
    }

    @Test
    @DisplayName("TC_VAL_09: Deve falhar se Fator de Carga for > 1.0 (Regra 0-1)")
    void shouldFailForInvalidLoadFactor() {
        String[] parts = {"TO", "500.0", "10.0", "Camiao", "Diesel", "1.5", "0.1"};
        assertThrows(NumberFormatException.class, () -> validator.validate(parts));
    }

    @Test
    @DisplayName("TC_VAL_10: Deve falhar se Retorno Vazio for < 0.0 (Regra 0-1)")
    void shouldFailForInvalidEmptyReturn() {
        String[] parts = {"TO", "500.0", "10.0", "Camiao", "Diesel", "0.8", "-0.1"};
        assertThrows(NumberFormatException.class, () -> validator.validate(parts));
    }
}