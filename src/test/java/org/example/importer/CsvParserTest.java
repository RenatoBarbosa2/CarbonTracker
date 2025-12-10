package org.example.importer;

import org.example.model.HubOperation;
import org.example.model.TransportChainElement;
import org.example.model.TransportOperation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CsvParserTest {

    private CsvParser parser;

    @BeforeEach
    void setUp() {
        parser = new CsvParser();
    }

    @Test
    @DisplayName("TC_PAR_01: Deve converter TO e mapear TODOS os campos novos")
    void shouldParseTransportOperationComplete() {
        String[] parts = {"TO", "500.0", "10.0", "Camiao", "Diesel", "0.8", "0.2"};

        TransportChainElement result = parser.parse(parts);
        assertNotNull(result);
        assertTrue(result instanceof TransportOperation);

        TransportOperation to = (TransportOperation) result;

        assertEquals(500.0, to.getDistance());
        assertEquals(10.0, to.getLoad());
        assertEquals("Camiao", to.getVehicleType());
        assertEquals("Diesel", to.getFuelType(), "Combustível deve ser mapeado");
        assertEquals(0.8, to.getLoadFactor(), 0.001, "Fator de carga deve ser mapeado");
        assertEquals(0.2, to.getEmptyReturn(), 0.001, "Empty Return deve ser mapeado");
    }

    @Test
    @DisplayName("TC_PAR_02: Deve converter HO corretamente")
    void shouldParseHubOperation() {
        String[] parts = {"HO", "Porto Leixoes", "1000.0", "0.25"};

        TransportChainElement result = parser.parse(parts);

        assertNotNull(result);
        assertTrue(result instanceof HubOperation);

        HubOperation ho = (HubOperation) result;
        assertEquals("Porto Leixoes", ho.getTypeName());
        assertEquals(1000.0, ho.getEnergyConsumption());
        assertEquals(0.25, ho.getEmissionFactor());
    }

    @Test
    @DisplayName("TC_PAR_03: Deve retornar null para tipos não mapeados (Segurança)")
    void shouldReturnNullForUnknownType() {
        String[] parts = {"UNKNOWN", "Dados"};
        assertNull(parser.parse(parts), "Deve retornar null se não souber o que fazer com o tipo");
    }
}