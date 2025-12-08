package br.com.sistemafrota.dao;

import br.com.sistemafrota.model.Movimentacao;
import br.com.sistemafrota.utils.CsvUtils;
import br.com.sistemafrota.utils.DateUtils;
import br.com.sistemafrota.utils.FileUtils;
import br.com.sistemafrota.utils.IdGenerator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

//DAO responsável por registrar e consultar movimentações.

public class MovimentacaoDAO {

    private static final String CAMINHO = "src/main/resources/data/movimentacoes.csv";

    //Registra uma nova movimentação (ID automático).

    public void salvar(Movimentacao m) {

        List<String> linhas = FileUtils.lerLinhas(CAMINHO);
        int novoId = IdGenerator.gerarProximoId(linhas);
        m.setIdMov(novoId);

        String linha = CsvUtils.csv(
                String.valueOf(m.getIdMov()),
                String.valueOf(m.getIdVeiculo()),
                String.valueOf(m.getIdTipo()),
                m.getDescricao(),
                DateUtils.dataParaString(m.getData()),
                String.valueOf(m.getValor())
        );

        FileUtils.adicionarLinha(CAMINHO, linha);
    }

    //Lê todas as movimentações do CSV.

    public List<Movimentacao> listar() {

        List<Movimentacao> lista = new ArrayList<>();
        List<String> linhas = FileUtils.lerLinhas(CAMINHO);

        for (String linha : linhas) {

            List<String> c = CsvUtils.parseLinha(linha);

            Movimentacao m = new Movimentacao(
                    Integer.parseInt(c.get(0)),
                    Integer.parseInt(c.get(1)),
                    Integer.parseInt(c.get(2)),
                    c.get(3),
                    DateUtils.stringParaData(c.get(4)),
                    Double.parseDouble(c.get(5))
            );

            lista.add(m);
        }

        return lista;
    }

    //Filtra movimentações por veículo.

    public List<Movimentacao> listarPorVeiculo(int idVeiculo) {

        List<Movimentacao> filtradas = new ArrayList<>();

        for (Movimentacao m : listar()) {
            if (m.getIdVeiculo() == idVeiculo)
                filtradas.add(m);
        }

        return filtradas;
    }

    //Filtra movimentações por mês/ano.

    public List<Movimentacao> listarPorMes(int mes, int ano) {

        List<Movimentacao> filtradas = new ArrayList<>();

        for (Movimentacao m : listar()) {

            if (m.getData().getMonthValue() == mes &&
                    m.getData().getYear() == ano) {
                filtradas.add(m);
            }
        }

        return filtradas;
    }

    //Filtra movimentações por ano.

    public List<Movimentacao> listarPorAno(int ano) {

        List<Movimentacao> filtradas = new ArrayList<>();

        for (Movimentacao m : listar()) {
            if (m.getData().getYear() == ano)
                filtradas.add(m);
        }

        return filtradas;
    }

    //Filtra movimentações por tipo de despesa.

    public List<Movimentacao> listarPorTipo(int idTipo) {

        List<Movimentacao> filtradas = new ArrayList<>();

        for (Movimentacao m : listar()) {
            if (m.getIdTipo() == idTipo)
                filtradas.add(m);
        }

        return filtradas;
    }

    // Filtra movimentações por veículo e ano (útil para "multas por veículo no ano").

    public List<Movimentacao> listarPorVeiculoEAno(int idVeiculo, int ano) {

        List<Movimentacao> filtradas = new ArrayList<>();

        for (Movimentacao m : listar()) {

            if (m.getIdVeiculo() == idVeiculo &&
                    m.getData().getYear() == ano) {
                filtradas.add(m);
            }
        }

        return filtradas;
    }
}
