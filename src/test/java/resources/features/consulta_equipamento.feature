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