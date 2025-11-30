package steps;

import io.cucumber.java.pt.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

import br.com.cesar.sage_spring_bdd.model.Equipamento;
import br.com.cesar.sage_spring_bdd.model.Manutencao;
import br.com.cesar.sage_spring_bdd.service.EquipamentoService;

public class ConsultaEquipamentoSteps {

    private final EquipamentoService equipamentoService = new EquipamentoService();
    private Equipamento resultadoPesquisa;
    private String mensagemSistema;

    @Dado("que existem equipamentos cadastrados no sistema")
    public void equipamentos_cadastrados(io.cucumber.datatable.DataTable dataTable) {
        equipamentoService.limparBanco();
        dataTable.asMaps().forEach(map -> {
            Equipamento eq = new Equipamento(
                    map.get("codigo"),
                    map.get("nome"),
                    map.get("categoria"),
                    map.get("status"));
            equipamentoService.cadastrar(eq);
        });
    }

    @E("o equipamento {string} possui histórico de manutenções")
    public void equipamento_possui_historico(String codigo, io.cucumber.datatable.DataTable dataTable) {
        Equipamento eq = equipamentoService.buscarPorCodigo(codigo);
        if (eq != null) {
            List<Manutencao> historico = new ArrayList<>();
            dataTable.asMaps().forEach(map -> {
                historico.add(new Manutencao(
                        map.get("data"),
                        map.get("tipo"),
                        map.get("descricao")));
            });
            eq.setHistorico(historico);
        }
    }

    @Quando("o técnico busca por {string}")
    public void busca_por_nome(String nomeOuCodigo) {
        resultadoPesquisa = equipamentoService.buscarPorNome(nomeOuCodigo);
        if (resultadoPesquisa == null) {
            mensagemSistema = "Equipamento não encontrado";
        }
    }

    @Quando("o técnico busca pelo código {string}")
    public void busca_por_codigo(String codigo) {
        resultadoPesquisa = equipamentoService.buscarPorCodigo(codigo);
        if (resultadoPesquisa == null) {
            mensagemSistema = "Equipamento não encontrado";
        }
    }

    @Então("o sistema deve exibir os detalhes do equipamento {string}")
    public void exibe_detalhes(String codigoEsperado) {
        assertNotNull(resultadoPesquisa, "Nenhum equipamento retornado");
        assertEquals(codigoEsperado, resultadoPesquisa.getCodigo());
    }

    @E("o status atual deve ser {string}")
    public void valida_status(String statusEsperado) {
        assertEquals(statusEsperado, resultadoPesquisa.getStatus());
    }

    @E("o sistema deve listar o histórico de manutenções relacionadas")
    public void valida_historico() {
        assertNotNull(resultadoPesquisa.getHistorico());
        assertFalse(resultadoPesquisa.getHistorico().isEmpty());
    }

    @Então("o sistema deve exibir a mensagem {string}")
    public void valida_mensagem(String mensagemEsperada) {
        assertEquals(mensagemEsperada, mensagemSistema);
    }
}