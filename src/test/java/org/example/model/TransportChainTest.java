package org.example.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TransportChainTest {

    @Test
    @DisplayName("TC_01: Criar Cadeia de Transporte vazia")
    void shouldCreateEmptyTransportChain() {
        TransportChain chain = new TransportChain();
        assertNotNull(chain);
        assertTrue(chain.getElements().isEmpty(), "A cadeia deve iniciar vazia");
    }

    @Test
    @DisplayName("TC_02: Adicionar elemento TO (Transporte)")
    void shouldAddTransportOperation() {
        TransportChain chain = new TransportChain();
        TransportOperation to = new TransportOperation(500.0, 10.0, "Camião", "Diesel", 0.8, 0.1);

        chain.addElement(to);

        assertEquals(1, chain.getElements().size());
        assertEquals("TO", chain.getElements().get(0).getType());
        assertEquals(500.0, ((TransportOperation) chain.getElements().get(0)).getDistance(), 0.001);
        assertEquals("Diesel", ((TransportOperation) chain.getElements().get(0)).getFuelType());
    }

    @Test
    @DisplayName("TC_03: Adicionar elemento HO (Hub)")
    void shouldAddHubOperation() {
        TransportChain chain = new TransportChain();
        HubOperation ho = new HubOperation("Eletricidade", 1000.0, 0.25);
        chain.addElement(ho);

        assertEquals(1, chain.getElements().size());
        assertEquals("HO", chain.getElements().get(0).getType());
    }

    @Test
    @DisplayName("TC_04: Validar ordem sequencial TO → HO → TO")
    void shouldPreserveInsertionOrder() {
        TransportChain chain = new TransportChain();
        TransportOperation to1 = new TransportOperation(100.0, 5.0, "Camião", "Diesel", 1.0, 0.0);
        HubOperation ho = new HubOperation("Eletricidade", 200.0, 0.20);
        TransportOperation to2 = new TransportOperation(50.0, 2.0, "Carrinha", "Eletrico", 0.5, 0.0);

        chain.addElement(to1);
        chain.addElement(ho);
        chain.addElement(to2);

        assertEquals(3, chain.getElements().size());
        assertEquals("TO", chain.getElements().get(0).getType());
        assertEquals("HO", chain.getElements().get(1).getType());
        assertEquals("TO", chain.getElements().get(2).getType());
    }

    @Test
    @DisplayName("TC_05: Excecao para distancia negativa em TO")
    void shouldThrowForNegativeDistanceInTO() {
        assertThrows(IllegalArgumentException.class,
                () -> new TransportOperation(-100.0, 10.0, "Camião", "Diesel", 0.8, 0.0));
    }
}