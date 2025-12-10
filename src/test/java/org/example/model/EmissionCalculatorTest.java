package org.example.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmissionCalculatorTest {

    private EmissionCalculator calculator;

    private static final double DELTA = 0.01;

    @BeforeEach
    void setUp() {
        calculator = new EmissionCalculator();
    }

    @Test
    @DisplayName("TC_01: Validar calculo de Atividade (t.km)")
    void shouldCalculateActivityCorrectly() {
        double distance = 500.0;
        double load = 10.0;

        double result = calculator.calculateActivity(distance, load);

        assertEquals(5000.0, result, DELTA, "A atividade deve ser Massa * Distancia");
    }

    @Test
    @DisplayName("TC_02: Validar estimativa de consumo de combustivel")
    void shouldEstimateFuelConsumption() {

        double activity = 5000.0;
        double avgConsumption = 0.035;

        double result = calculator.estimateConsumption(activity, avgConsumption);

        assertEquals(175.0, result, DELTA, "O consumo deve ser Atividade * Media");
    }

    @Test
    @DisplayName("TC_03: Validar calculo de emissoes TTW")
    void shouldCalculateTTWEmissions() {

        double fuelConsumed = 175.0;
        double ttwFactor = 3.16;

        double result = calculator.calculateLinearEmission(fuelConsumed, ttwFactor);

        assertEquals(553.0, result, DELTA, "Erro no calculo TTW");
    }

    @Test
    @DisplayName("TC_04: Validar cálculo de emissoes WTT")
    void shouldCalculateWTTEmissions() {

        double fuelConsumed = 175.0;
        double wttFactor = 0.38;

        double result = calculator.calculateLinearEmission(fuelConsumed, wttFactor);

        assertEquals(66.5, result, DELTA, "Erro no cálculo WTT");
    }

    @Test
    @DisplayName("TC_05: Validar cálculo total WTW (Soma)")
    void shouldCalculateTotalWTW() {

        double ttw = 553.0;
        double wtt = 66.5;

        double result = calculator.sumEmissions(ttw, wtt);

        assertEquals(619.5, result, DELTA, "WTW deve ser a soma de TTW + WTT");
    }

    @Test
    @DisplayName("TC_06: Validar fluxo completo de integração (Exemplo Enunciado)")
    void shouldCalculateCompleteFlowWithSecondaryData() {

        double distance = 500.0;
        double load = 10.0;
        double avgConsumption = 0.035;
        double ttwFactor = 3.16;
        double wttFactor = 0.38;

        double result = calculator.calculateTotalWTWSecondary(distance, load, avgConsumption, ttwFactor, wttFactor);

        assertEquals(619.5, result, DELTA, "O calculo integrado falhou para os dados do enunciado");
    }

    @Test
    @DisplayName("TC_07: Validar calculo com Distância Zero")
    void shouldReturnZeroEmissionsForZeroDistance() {
        double distance = 0.0;
        double load = 10.0;
        double avgConsumption = 0.035;
        double ttwFactor = 3.16;
        double wttFactor = 0.38;

        double result = calculator.calculateTotalWTWSecondary(distance, load, avgConsumption, ttwFactor, wttFactor);

        assertEquals(0.0, result, DELTA, "Distancia zero deve resultar em zero emissoes");
    }

    @Test
    @DisplayName("TC_08: Validar calculo com Carga Zero")
    void shouldReturnZeroEmissionsForZeroLoad() {
        double distance = 500.0;
        double load = 0.0;
        double avgConsumption = 0.035;
        double ttwFactor = 3.16;
        double wttFactor = 0.38;

        double result = calculator.calculateTotalWTWSecondary(distance, load, avgConsumption, ttwFactor, wttFactor);

        assertEquals(0.0, result, DELTA, "Carga zero deve resultar em zero emissoes");
    }

    @Test
    @DisplayName("TC_09: Validar excecao para Distancia Negativa")
    void shouldThrowExceptionForNegativeDistance() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateActivity(-100.0, 10.0);
        }, "Deve lancar excecao para distancia negativa");
    }

    @Test
    @DisplayName("TC_10: Validar excecao para Carga Negativa")
    void shouldThrowExceptionForNegativeLoad() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateActivity(500.0, -50.0);
        }, "Deve lancar excecao para carga negativa");
    }

    @Test
    @DisplayName("TC_11: Validar excecao para Consumo Medio Negativo")
    void shouldThrowExceptionForNegativeAvgConsumption() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.estimateConsumption(5000.0, -3.5);
        }, "Deve lancar excecao para consumo medio negativo");
    }

    @Test
    @DisplayName("TC_12: Validar excecao para Fator de Emissao Negativo")
    void shouldThrowExceptionForNegativeEmissionFactor() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateLinearEmission(100.0, -1.0);
        }, "Deve lancar excecao para fator de emissao negativo");
    }

    @Test
    @DisplayName("TC_13: Validar cálculo de emissões TTW com Consumo Real")
    void shouldCalculateTTWWithRealConsumption() {
        double realConsumption = 100.0;
        double ttwFactor = 3.16;

        double result = calculator.calculateLinearEmission(realConsumption, ttwFactor);

        assertEquals(316.0, result, DELTA, "Cálculo TTW incorreto para dados reais.");
    }

    @Test
    @DisplayName("TC_14: Validar calculo de emissões WTT com Consumo Real")
    void shouldCalculateWTTWithRealConsumption() {
        double realConsumption = 100.0;
        double wttFactor = 0.38;

        double result = calculator.calculateLinearEmission(realConsumption, wttFactor);

        assertEquals(38.0, result, DELTA, "Calculo WTT incorreto para dados reais.");
    }

    @Test
    @DisplayName("TC_15: Validar total WTW com Dados Primarios")
    void shouldCalculateTotalWTWPrimary() {
        double realConsumption = 100.0;
        double ttwFactor = 3.16;
        double wttFactor = 0.38;

        double result = calculator.calculateTotalWTWPrimary(realConsumption, ttwFactor, wttFactor);

        assertEquals(354.0, result, DELTA, "Total WTW incorreto para dados reais.");
    }

    @Test
    @DisplayName("TC_16: Validar PRIORIDADE dos Dados Primarios sobre Secundarios")
    void shouldPrioritizeRealConsumptionOverEstimate() {
        Double realConsumption = 100.0;

        double distance = 5000.0;
        double load = 20.0;
        double avgConsumption = 0.5;

        double ttwFactor = 3.16;
        double wttFactor = 0.38;

        double result = calculator.calculateWithPriority(
                realConsumption,
                distance, load, avgConsumption,
                ttwFactor, wttFactor);

        assertEquals(354.0, result, DELTA, "O sistema falhou em priorizar o consumo real.");
    }

    @Test
    @DisplayName("TC_16_B: Validar uso de Dados Secundarios quando Primario e Nulo")
    void shouldFallbackToSecondaryIfRealConsumptionIsNull() {
        Double realConsumption = null;

        double distance = 500.0;
        double load = 10.0;
        double avgConsumption = 0.035;

        double ttwFactor = 3.16;
        double wttFactor = 0.38;

        double result = calculator.calculateWithPriority(
                realConsumption,
                distance, load, avgConsumption,
                ttwFactor, wttFactor);

        assertEquals(619.5, result, DELTA, "Deveria usar estimativa quando nao ha dados reais.");
    }

    @Test
    @DisplayName("TC_17: Validar calculo com Consumo Real igual a Zero (Fronteira)")
    void shouldReturnZeroForZeroRealConsumption() {
        double realConsumption = 0.0;

        double result = calculator.calculateTotalWTWPrimary(realConsumption, 3.16, 0.38);

        assertEquals(0.0, result, DELTA);
    }

    @Test
    @DisplayName("TC_18: Validar excecao para Consumo Real Negativo")
    void shouldThrowExceptionForNegativeRealConsumption() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateTotalWTWPrimary(-50.0, 3.16, 0.38);
        }, "Deve lançar exceção para consumo real negativo.");
    }

    @Test
    @DisplayName("TC_19: Validar integracao para Veículos Eletricos (EV)")
    void shouldCalculateEVIntegration() {
        double realEnergy = 200.0;
        double ttwFactor = 0.0;
        double wttFactor = 0.25;

        double result = calculator.calculateTotalWTWPrimary(realEnergy, ttwFactor, wttFactor);

        assertEquals(50.0, result, DELTA, "Erro no calculo para Veículo Eletrico.");
    }

    @Test

    @DisplayName("TC_20: Validar calculo de emissoes de Eletricidade em Hub")

    void shouldCalculateHubElectricityEmissions() {

        double energyConsumption = 1000.0;

        double emissionFactor = 0.25;

        double result = calculator.calculateHubEmissions(energyConsumption, emissionFactor);

        assertEquals(250.0, result, DELTA, "Calculo incorreto para eletricidade em Hub.");

    }

    @Test

    @DisplayName("TC_21: Validar cálculo de emissoes com Combustivel Estacionario")

    void shouldCalculateHubFuelEmissions() {

        double fuelConsumption = 50.0;

        double emissionFactor = 2.8;

        double result = calculator.calculateHubEmissions(fuelConsumption, emissionFactor);

        assertEquals(140.0, result, DELTA, "Calculo incorreto para combustivel estacionario.");

    }

    @Test

    @DisplayName("TC_22: Validar calculo com Consumo de Energia Zero (Fronteira)")

    void shouldReturnZeroForZeroHubEnergy() {

        double result = calculator.calculateHubEmissions(0.0, 0.25);

        assertEquals(0.0, result, DELTA, "Energia zero deve resultar em zero emissoes.");

    }

    @Test

    @DisplayName("TC_23: Validar calculo com Energia 100% Renovavel (Fator Zero)")

    void shouldReturnZeroForZeroEmissionFactorHub() {

        double result = calculator.calculateHubEmissions(5000.0, 0.0);

        assertEquals(0.0, result, DELTA, "Fator zero deve resultar em zero emissoes.");

    }

    @Test

    @DisplayName("TC_24: Validar regra de negocio (Ignorar Refrigeracao)")

    void shouldIgnoreRefrigerationLossesImplicitly() {

        double energy = 100.0;

        double factor = 0.5;

        double result = calculator.calculateHubEmissions(energy, factor);

        assertEquals(50.0, result, DELTA);

    }

    @Test

    @DisplayName("TC_25: Validar excecao para Consumo de Energia Negativo")

    void shouldThrowExceptionForNegativeHubEnergy() {

        assertThrows(IllegalArgumentException.class, () -> {

            calculator.calculateHubEmissions(-100.0, 0.25);

        }, "Deve lançar excecao para energia negativa.");

    }

    @Test

    @DisplayName("TC_26: Validar excecao para Fator de Emissão Negativo")

    void shouldThrowExceptionForNegativeHubFactor() {

        assertThrows(IllegalArgumentException.class, () -> {

            calculator.calculateHubEmissions(1000.0, -0.5);

        }, "Deve lançar excecao para fator negativo.");

    }

}