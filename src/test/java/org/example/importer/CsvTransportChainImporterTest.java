package org.example.importer;

import org.example.model.HubOperation;
import org.example.model.TransportChain;
import org.example.model.TransportOperation;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class CsvTransportChainImporterTest {

    @Test
    @DisplayName("TC_IMP_01: Integração - Importar ficheiro com Múltiplas Linhas")
    void shouldImportChainCorrectly(@TempDir Path tempDir) throws IOException {
        File csvFile = tempDir.resolve("teste_integracao.csv").toFile();
        try (FileWriter writer = new FileWriter(csvFile)) {
            writer.write("TO,500.0,10.0,Camiao,Diesel,0.8,0.1\n");
            writer.write("HO,Porto,1000.0,0.25\n");
            writer.write("TO,50.0,5.0,Van,Eletrico,1.0,0.0");
        }

        CsvTransportChainImporter importer = new CsvTransportChainImporter();

        TransportChain chain = importer.importChain(csvFile.getAbsolutePath());

        assertNotNull(chain);
        assertEquals(3, chain.getElements().size(), "Deve importar exatamente 3 elementos");

        assertTrue(chain.getElements().get(0) instanceof TransportOperation);
        assertTrue(chain.getElements().get(1) instanceof HubOperation);
        assertTrue(chain.getElements().get(2) instanceof TransportOperation);

        TransportOperation lastTo = (TransportOperation) chain.getElements().get(2);
        assertEquals("Eletrico", lastTo.getFuelType());
    }

    @Test
    @DisplayName("TC_IMP_02: Deve ignorar linhas em branco")
    void shouldIgnoreEmptyLines(@TempDir Path tempDir) throws IOException {
        File csvFile = tempDir.resolve("teste_vazios.csv").toFile();
        try (FileWriter writer = new FileWriter(csvFile)) {
            writer.write("\n");
            writer.write("HO,Porto,100,0.1\n");
            writer.write("   \n");
            writer.write("TO,100,10,C,D,1,0\n");
        }

        CsvTransportChainImporter importer = new CsvTransportChainImporter();
        TransportChain chain = importer.importChain(csvFile.getAbsolutePath());

        assertEquals(2, chain.getElements().size(), "Deve ter ignorado as linhas vazias");
    }

    @Test
    @DisplayName("TC_IMP_03: Deve lançar exceção se ficheiro não existir")
    void shouldThrowIfFileDoesNotExist() {
        CsvTransportChainImporter importer = new CsvTransportChainImporter();
        assertThrows(IOException.class, () -> {
            importer.importChain("caminho/que/nao/existe.csv");
        });
    }

    @Test
    @DisplayName("TC_IMP_04: Deve propagar erro de validação (Integração com Validator)")
    void shouldThrowValidationException(@TempDir Path tempDir) throws IOException {
        File csvFile = tempDir.resolve("teste_invalido.csv").toFile();
        try (FileWriter writer = new FileWriter(csvFile)) {
            writer.write("TO,500.0");
        }

        CsvTransportChainImporter importer = new CsvTransportChainImporter();

        assertThrows(IllegalArgumentException.class, () -> {
            importer.importChain(csvFile.getAbsolutePath());
        });
    }
}