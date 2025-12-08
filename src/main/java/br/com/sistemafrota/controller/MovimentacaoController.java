package br.com.sistemafrota.controller;

import br.com.sistemafrota.dao.MovimentacaoDAO;
import br.com.sistemafrota.dao.TipoDespesaDAO;
import br.com.sistemafrota.dao.VeiculoDAO;
import br.com.sistemafrota.model.Movimentacao;
import br.com.sistemafrota.model.TipoDespesa;
import br.com.sistemafrota.model.Veiculo;

import java.time.LocalDate;
import java.util.List;

//Controller das movimentações. Valida regras e conversa com DAO + outros controllers.

public class MovimentacaoController {

    private MovimentacaoDAO dao = new MovimentacaoDAO();
    private VeiculoDAO veiculoDAO = new VeiculoDAO();
    private TipoDespesaDAO tipoDAO = new TipoDespesaDAO();

    //Registra uma nova movimentação com todas as validações necessárias.

    public void registrar(int idVeiculo, int idTipo, String descricao, LocalDate data, double valor) {

        // Valida veículo existente
        Veiculo v = veiculoDAO.listar()
                .stream()
                .filter(ve -> ve.getIdVeiculo() == idVeiculo)
                .findFirst()
                .orElse(null);

        if (v == null)
            throw new RuntimeException("Veículo não encontrado.");

        // Valida tipo de despesa existente
        TipoDespesa tipo = tipoDAO.buscarPorId(idTipo);
        if (tipo == null)
            throw new RuntimeException("Tipo de despesa não encontrado.");

        // Outras validações
        if (descricao == null || descricao.isBlank())
            throw new RuntimeException("Descrição inválida.");

        if (data == null)
            throw new RuntimeException("Data inválida.");

        if (valor <= 0)
            throw new RuntimeException("Valor deve ser maior que zero.");

        // Cria o objeto
        Movimentacao m = new Movimentacao(
                0,
                idVeiculo,
                idTipo,
                descricao,
                data,
                valor
        );

        // Persiste
        dao.salvar(m);
    }

    //Métodos de consulta.

    public List<Movimentacao> listarTodas() {
        return dao.listar();
    }

    public List<Movimentacao> listarPorVeiculo(int id) {
        return dao.listarPorVeiculo(id);
    }

    public List<Movimentacao> listarPorMes(int mes, int ano) {
        return dao.listarPorMes(mes, ano);
    }

    public List<Movimentacao> listarPorAno(int ano) {
        return dao.listarPorAno(ano);
    }

    public List<Movimentacao> listarPorTipo(int idTipo) {
        return dao.listarPorTipo(idTipo);
    }

    public List<Movimentacao> listarPorVeiculoEAno(int idVeiculo, int ano) {
        return dao.listarPorVeiculoEAno(idVeiculo, ano);
    }
}
