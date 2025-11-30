# BDD‑SAGE — Sistema de Acompanhamento e Gerenciamento de Equipamentos Hospitalares

O **BDD‑SAGE** é um projeto de exemplo que aplica os conceitos de **Behavior-Driven Development (BDD)**  
ao sistema SAGE — uma aplicação web voltada à **gestão e manutenção de equipamentos hospitalares**.

Este projeto foca na **História de Usuário HU‑002**: *Consulta de Equipamento*.

---

## **HU‑002 — Consulta de Equipamento**

**História do Usuário:**  
> Como **técnico de manutenção**, quero **consultar um equipamento pelo código, nome ou categoria**,  
> para **visualizar seu status atual e o histórico de manutenções**.

### Critérios de Aceitação
- A busca deve aceitar **nome**, **código** ou **categoria**;  
- O sistema deve mostrar:
  - Dados do equipamento (código, nome, categoria);
  - **Status atual** (Em funcionamento, Em manutenção, Desativado);
  - **Histórico completo** de manutenções;  
- Caso o equipamento não exista, deve exibir a mensagem: **"Equipamento não encontrado"**.

### Regras de Negócio
- **RN1:** Cada equipamento possui um identificador único;  
- **RN2:** O status exibido reflete a última Ordem de Serviço vinculada;  
- **RN3:** Todo o histórico deve incluir manutenções preventivas e corretivas.

---

## **Cenários BDD (Gherkin)**

```gherkin
Feature: Consulta de Equipamento

  Background:
    Dado que existem equipamentos cadastrados no sistema
      | codigo | nome                 | categoria     | status           |
      | EQ-001 | Bomba de Infusão     | Terapia       | Em funcionamento |
      | EQ-002 | Ventilador Pulmonar  | Suporte Vital | Em manutenção    |

    E o equipamento "EQ-001" possui histórico de manutenções
      | data       | tipo       | descricao                  |
      | 2024-03-12 | Preventiva | Calibração anual            |
      | 2024-06-22 | Corretiva  | Troca de válvula de pressão |

  Scenario: Consultar equipamento por nome
    Quando o técnico busca por "Bomba de Infusão"
    Então o sistema deve exibir os detalhes do equipamento "EQ-001"
    E o status atual deve ser "Em funcionamento"
    E o sistema deve listar o histórico de manutenções relacionadas

  Scenario: Consultar equipamento por código
    Quando o técnico busca pelo código "EQ-002"
    Então o sistema deve exibir os detalhes do equipamento "Ventilador Pulmonar"
    E o status atual deve ser "Em manutenção"

  Scenario: Consultar equipamento inexistente
    Quando o técnico busca por "Desfibrilador"
    Então o sistema deve exibir a mensagem "Equipamento não encontrado"