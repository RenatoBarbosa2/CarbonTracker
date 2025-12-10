#  ESII2526-GrupoL-CarbonTracker

## Name
**CarbonTracker** - Aplicação para Cálculo de Emissões de Carbono na Logística de Transporte.

---

## Description
Este projeto é um Trabalho Prático (TP) da Unidade Curricular de **Engenharia de Software II** (ESII) da Licenciatura em Engenharia Informática. O objetivo é desenvolver uma aplicação em **Java** para calcular as **emissões de Gases de Efeito de Estufa (GEE)** relacionadas com as operações de logística de transporte.

A **EPIC** do projeto é:
> "Enquanto responsável de planeamento e logística, quero compreender o impacto ambiental da cadeia de transporte desde o expedidor, até ao destinatário."

O processo de desenvolvimento do produto de software deve seguir práticas de **garantia de qualidade** e utilizar a metodologia **SCRUM**.

### Features (Funcionalidades)

O sistema deve permitir:
* **Modelar a Cadeia de Transporte** (TC), manualmente ou importando informação através de um ficheiro CSV.
* Carregar **dados primários** (reais do negócio).
* Carregar **dados secundários** (valores médios de datasets).
* Calcular o Emissões (GEE), com base em dados primários e/ou secundários.
* Apresentar resultados com filtros: Por TCE, por tipo de TCE (**TO** - Transporte ou **HO** - Hub), por características de TO (modo, distância, carga) ou Resultados globais (**Cradle-to-Gate**).

---


## Visuals
A apresentação do trabalho deve ser feita com recurso a um **vídeo (2 min máximo)**, demonstrando o modelo de desenvolvimento, passando por todas as fases e utilizando todas as ferramentas envolvidas.


---

## Installation (Instalação e Requisitos)

Toda a componente de desenvolvimento deverá ser em **linguagem Java**.

1.  **Clonar o Repositório:**
    ```bash
    cd existing_repo
    git remote add origin [http://gitlab.estg.ipp.pt/esii2526-grupol-tp/esii2526-grupol-carbontracker.git](http://gitlab.estg.ipp.pt/esii2526-grupol-tp/esii2526-grupol-carbontracker.git)
    git branch -M master
    git push -uf origin master
    ```

### Requirements (Ferramentas Obrigatórias)

| Ferramenta | Tipo | Propósito |
| :--- | :--- | :--- |
| **Java** | Linguagem | Usada para o desenvolvimento do motor de cálculo e especificação de testes. |
| **GitLab** | Plataforma | Controlo de Versões, CI/CD, Issue Tracker e Boards ágeis. |
| **Gradle** | Build Tool | Configuração e automação de *builds* de software. |
| **jUnit 5** | Framework | Codificação dos testes especificados. |
| **Jacoco** | Ferramenta | Análise de cobertura do código. |
| **PMD** | Ferramenta | Análise estática de código e *checkstyle*. |

---

## Usage (Metodologia de Cálculo)

O cálculo de emissões pode ser feito com base em **dados primários** (reais do negócio, fornecidos pelo utilizador) ou **dados secundários** (valores médios, obtidos através de datasets).

### 1. Fórmulas Chave

1.  **Emissões GEE por Operação (TO/HO)**: Corresponde à soma das emissões para a operação.
    $$GEE_{TO/HO} = \sum_i (E_i \times EF_i) \text{}$$
    *Onde:* $E_i$ é o consumo de energia/combustível e $EF_i$ é o Fator de Emissão.
2.  **Total de Emissões (WTW)**:
    $$\text{Total de Emissões} (WTW) = TTW + WTT \text{}$$
3.  **Intensidade de Emissões** (para *benchmarking*):
    $$\text{Intensidade Emissões} = \frac{\text{GEE Total}}{\text{Dados da Atividade}} \text{}$$

### 2. Ajuste de Rota e Carga

* **Distância Total Ajustada:** $\text{Distância Total} = \text{Distância de Carga} \times (1+ \text{Fator ER})$.
* **Carga Efetiva:** $\text{Carga Efetiva} = \text{Capacidade do Veículo} \times \text{Fator de Carga}$.

---

## Support (Suporte e Gestão Ágil)

O processo de desenvolvimento será baseado em **SCRUM**, com *sprints* de uma semana.

* **Grupos de Trabalho:** Devem ser de **exatamente 5 elementos**.
* **Gestão Ágil:** Utilizar a gestão de *issues* e **Scrum Boards** no GitLab para gerir o desenvolvimento em equipa.
* **Artefactos em Avaliação Semanal:** User Stories implementadas, código fonte (aplicação e testes), análise dos testes, gestão do repositório Git e resultado das inspeções de código.
* **Submissão:** A submissão dos resultados finais deverá ser efetuada via **Moodle** (além dos artefactos no GitLab).

---

## Roadmap (Cronograma)

O cronograma segue as três macro fases do SCRUM: Pre-game, Game e Pos-game.

| Etapa | Objetivo | Artefactos/Atividades | Data |
| :--- | :--- | :--- | :--- |
| **Pre-Game** | Plano + Arquitetura | SCM Plan; Arquitetura de Alto Nível; Configuração do GitLab. | até 7 de novembro |
| **Game** | Execução de Sprints | Execução seguindo **TDD**: detalhe de requisitos, design, testes, codificação, inspeção de código, *build* e entrega. | a cada semana (4 sprints) |
| **Milestone #1** | Avaliação Intermédia | Foco nos testes, documentação e resultados. | até 21 de novembro |
| **Pos-Game** | Demo + Fecho | Entrega Final. | Fim do Projeto: 15 de dezembro de 2025 |
| **Milestone #2** | Avaliação Final / Defesas | Apresentação dos resultados finais. | 15-19 de dezembro |

---

## Contributing (Práticas de SCM)

O grupo deve estabelecer mecanismos de suporte às principais tarefas de **Software Configuration Management (SCM)**.

**Requisitos SCM:**
* **Controlo de Versões:** Escolher e aplicar um padrão SCM para gestão das *codelines* (desenvolvimento com poucas *codelines*).
* **Integração Contínua (CI):** Testar e integrar recorrentemente (*commits* regulares).
* **Automação:** As tarefas de testes, análise de cobertura e inspeção de código devem ser despoletadas **automaticamente** na *release* semanal.
* **TDD:** Seguir uma abordagem **Test Driven Development** clara a cada *sprint*.

---

## Authors and acknowledgment

Este projeto é desenvolvido no âmbito da Unidade Curricular **Engenharia de Software II**.

**Docentes Responsáveis (dar permissões de visualização no GitLab):**
* Cristóvão Sousa (CDS)
* Ricardo Ferreira (RMF)

*(O Grupo de Trabalho deve substituir esta secção com os nomes dos 5 elementos do Grupo L e indicar o número do grupo, e.g., ESII2526-GrupoL)*

---


## Project status
**Em Curso** - Fase **Game** (Sprints Semanais).

**Métricas de Qualidade (Inspeção de Código):**
As seguintes métricas são recolhidas semanalmente via Jacoco e PMD:
* *Cyclomatic Complexity* (Nº de itens (métodos) $< 10$).
* *Cognitive Complexity* (Nº de itens (métodos) $< 10$).
* *Class Coupling*.
* *Class Cohesion* (GodClass).
* Taxa de cobertura de código nos testes unitários p/sprint ($[0-1]$).
* Taxa de cobertura de código na fase de integração contínua p/sprint ($[0-1]$).