package org.example;

import org.example.model.*;
import org.example.importer.CsvTransportChainImporter;

import java.io.IOException;

public class App {
    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("   DEMONSTRACAO DE CALCULO       ");
        System.out.println("============================================");

        EmissionCalculator calculator = new EmissionCalculator();

        System.out.println("\n[CENARIO 1] Transporte: Camiao (Dados Estimados)");
        System.out.println("Dados: 500km, 10 toneladas, Media 3.5L/100t.km");

        double distancia = 500.0;
        double carga = 10.0;
        double consumoMedio = 0.035;
        double fatorTTW = 3.16;
        double fatorWTT = 0.38;

        double resultadoEstimado = calculator.calculateTotalWTWSecondary(
                distancia, carga, consumoMedio, fatorTTW, fatorWTT);

        double atividade = calculator.calculateActivity(distancia, carga);
        double consumoEst = calculator.estimateConsumption(atividade, consumoMedio);

        System.out.println("-> Atividade Calculada: " + atividade + " t.km (Esperado: 5000)");
        System.out.println("-> Consumo Estimado:    " + consumoEst + " L    (Esperado: 175)");
        System.out.println("-> EMISSAO TOTAL (WTW): " + resultadoEstimado + " KgCO2e");

        if (Math.abs(resultadoEstimado - 619.5) < 0.1) {
            System.out.println("SUCESSO: O valor bate certo com o enunciado!");
        } else {
            System.out.println("ERRO: O valor diverge do enunciado.");
        }

        System.out.println("\n[CENARIO 2] Transporte: Camiao (Dados Reais)");
        System.out.println("O motorista entregou talao de 100 Litros.");
        System.out.println("O sistema deve ignorar os 500km e usar os 100L.");

        Double consumoReal = 100.0;

        double resultadoReal = calculator.calculateWithPriority(
                consumoReal,
                distancia, carga, consumoMedio,
                fatorTTW, fatorWTT);

        System.out.println("-> Consumo Real Input:  " + consumoReal + " L");
        System.out.println("-> EMISSAO TOTAL (WTW): " + resultadoReal + " KgCO2e");
        System.out.println("   (Calculo: 100 * (3.16 + 0.38) = 354.0)");

        System.out.println("\n[CENARIO 3] Hub: Armazem Frigorifico");
        System.out.println("Consumo: 1000 kWh Eletricidade (Fator 0.25)");

        double energiaHub = 1000.0;
        double fatorEletricidade = 0.25;

        double resultadoHub = calculator.calculateHubEmissions(energiaHub, fatorEletricidade);

        System.out.println("-> Consumo Energia:     " + energiaHub + " kWh");
        System.out.println("-> EMISSAO HUB:         " + resultadoHub + " KgCO2e");

        System.out.println("\n============================================");
        System.out.println("   CENARIO 4: Importacao via CSV     ");
        System.out.println("============================================");

        CsvTransportChainImporter importer = new CsvTransportChainImporter();
        String caminhoFicheiro = "dados_logistica.csv";

        try {
            System.out.println("A tentar ler o ficheiro: " + caminhoFicheiro);
            TransportChain cadeiaImportada = importer.importChain(caminhoFicheiro);

            System.out.println("Sucesso! Foram importados " + cadeiaImportada.getElements().size() + " elementos.");

            EmissionCalculator calc = new EmissionCalculator();
            double totalEmissoesCadeia = 0.0;

            int index = 1;
            for (TransportChainElement element : cadeiaImportada.getElements()) {
                System.out.print("Elemento #" + index + " [" + element.getType() + "]: ");

                double emissaoDestePasso = 0.0;

                if (element instanceof TransportOperation) {
                    TransportOperation to = (TransportOperation) element;
                    System.out.println("Transporte " + to.getVehicleType() +
                            " | Dist: " + to.getDistance() + "km | Carga: " + to.getLoad() + "t");


                    double consumoMedioEstimado = 0.035;
                    double ttw = 3.16;
                    double wtt = 0.38;

                    emissaoDestePasso = calc.calculateTotalWTWSecondary(
                            to.getDistance(), to.getLoad(), consumoMedioEstimado, ttw, wtt
                    );

                } else if (element instanceof HubOperation) {
                    HubOperation ho = (HubOperation) element;
                    System.out.println("Hub " + ho.getTypeName() +
                            " | Energia: " + ho.getEnergyConsumption());

                    emissaoDestePasso = calc.calculateHubEmissions(ho.getEnergyConsumption(), ho.getEmissionFactor());
                }

                System.out.printf("   -> Emissao estimada passo: %.2f KgCO2e%n", emissaoDestePasso);
                totalEmissoesCadeia += emissaoDestePasso;
                index++;
            }

            System.out.println("--------------------------------------------");
            System.out.printf("TOTAL EMISSOES DA CADEIA IMPORTADA: %.2f KgCO2e%n", totalEmissoesCadeia);

        } catch (IOException e) {
            System.err.println("ERRO CRITICO: Não foi possível ler o ficheiro CSV.");
            System.err.println("Verifique se o ficheiro 'dados_logistica.csv' está na raiz do projeto.");
        } catch (IllegalArgumentException e) {
            System.err.println("ERRO DE DADOS: O ficheiro CSV tem erros de formato.");
            System.err.println(e.getMessage());
        }


        System.out.println("\n============================================");
        System.out.println("   FIM DA DEMONSTRACAO                      ");
        System.out.println("============================================");
    }
}
