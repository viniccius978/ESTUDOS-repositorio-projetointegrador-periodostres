package br.com.sistemafrota.controller;

import br.com.sistemafrota.dao.MovimentacaoDAO;
import br.com.sistemafrota.dao.TipoDespesaDAO;
import br.com.sistemafrota.dao.VeiculoDAO;
import br.com.sistemafrota.model.Movimentacao;
import br.com.sistemafrota.model.TipoDespesa;
import br.com.sistemafrota.model.Veiculo;

import java.util.ArrayList;
import java.util.List;

//Controller especializado em cálculos e relatórios. Usa MovimentacaoDAO, TipoDespesaDAO e VeiculoDAO.

public class RelatorioController {

    private MovimentacaoDAO movDAO = new MovimentacaoDAO();
    private TipoDespesaDAO tipoDAO = new TipoDespesaDAO();
    private VeiculoDAO veiculoDAO = new VeiculoDAO();

    // 1. Relatório: despesas por veículo.

    public List<Movimentacao> despesasPorVeiculo(int idVeiculo) {
        return movDAO.listarPorVeiculo(idVeiculo);
    }

    // 2. Total da frota no mês.
    public double totalFrotaMes(int mes, int ano) {

        double total = 0;

        for (Movimentacao m : movDAO.listarPorMes(mes, ano)) {
            total += m.getValor();
        }

        return total;
    }

    // 3. Total de combustível no mês.
    public double totalCombustivel(int mes, int ano) {

        // Encontrar ID do tipo "Combustível"
        TipoDespesa combustivel = tipoDAO.buscarPorDescricao("Combustível");

        if (combustivel == null)
            return 0;

        double total = 0;

        for (Movimentacao m : movDAO.listarPorMes(mes, ano)) {
            if (m.getIdTipo() == combustivel.getIdTipo()) {
                total += m.getValor();
            }
        }

        return total;
    }

    //4. Somatório de IPVA no ano.

    public double totalIPVA(int ano) {

        TipoDespesa ipva = tipoDAO.buscarPorDescricao("IPVA");

        if (ipva == null)
            return 0;

        double total = 0;

        for (Movimentacao m : movDAO.listarPorAno(ano)) {
            if (m.getIdTipo() == ipva.getIdTipo())
                total += m.getValor();
        }

        return total;
    }

    // 5. Veículos inativos.

    public List<Veiculo> veiculosInativos() {
        return veiculoDAO.listarInativos();
    }

    // 6. Multas por veículo no ano.
    public List<Movimentacao> multasPorVeiculoAno(int idVeiculo, int ano) {

        TipoDespesa multa = tipoDAO.buscarPorDescricao("Multa");

        if (multa == null)
            return new ArrayList<>();

        List<Movimentacao> filtradas = new ArrayList<>();

        for (Movimentacao m : movDAO.listarPorVeiculoEAno(idVeiculo, ano)) {
            if (m.getIdTipo() == multa.getIdTipo()) {
                filtradas.add(m);
            }
        }

        return filtradas;
    }
}
