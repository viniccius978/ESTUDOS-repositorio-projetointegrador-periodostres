package br.com.sistemafrota.dao;

import br.com.sistemafrota.model.TipoDespesa;
import br.com.sistemafrota.utils.CsvUtils;
import br.com.sistemafrota.utils.FileUtils;
import br.com.sistemafrota.utils.IdGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

//DAO para leitura e gravação de Tipos de Despesa.

public class TipoDespesaDAO {

    private static final String CAMINHO = "src/main/resources/data/tiposDespesa.csv";

    //Salva um novo tipo de despesa.

    public void salvar(TipoDespesa tipo) {

        List<String> linhas = FileUtils.lerLinhas(CAMINHO);
        int novoId = IdGenerator.gerarProximoId(linhas);
        tipo.setIdTipo(novoId);

        String linha = CsvUtils.csv(
                String.valueOf(tipo.getIdTipo()),
                tipo.getDescricao()
        );

        FileUtils.adicionarLinha(CAMINHO, linha);
    }

    //Lista todos os tipos cadastrados.

    public List<TipoDespesa> listar() {

        List<TipoDespesa> lista = new ArrayList<>();
        List<String> linhas = FileUtils.lerLinhas(CAMINHO);

        for (String linha : linhas) {
            List<String> c = CsvUtils.parseLinha(linha);

            TipoDespesa tipo = new TipoDespesa(
                    Integer.parseInt(c.get(0)),
                    c.get(1)
            );

            lista.add(tipo);
        }

        return lista;
    }

    //Busca um tipo pelo ID.

    public TipoDespesa buscarPorId(int id) {

        for (TipoDespesa t : listar()) {
            if (t.getIdTipo() == id)
                return t;
        }

        return null;
    }

    //Busca um tipo pelo nome (Combustível, IPVA, Multa...).

    public TipoDespesa buscarPorDescricao(String descricao) {

        for (TipoDespesa t : listar()) {
            if (t.getDescricao().equalsIgnoreCase(descricao))
                return t;
        }

        return null;
    }

    public void deletar(int id) {
        List<String> linhas = FileUtils.lerLinhas(CAMINHO);
        List<String> novasLinhas = linhas.stream()
                .filter(linha -> {
                    List<String> campos = CsvUtils.parseLinha(linha);
                    return Integer.parseInt(campos.get(0)) != id;
                })
                .collect(Collectors.toList());
        FileUtils.reescreverArquivo(CAMINHO, novasLinhas);
    }

    public void atualizar(TipoDespesa tipoAtualizado) {
        List<String> linhas = FileUtils.lerLinhas(CAMINHO);
        List<String> novasLinhas = new ArrayList<>();

        for (String linha : linhas) {
            List<String> campos = CsvUtils.parseLinha(linha);
            if (Integer.parseInt(campos.get(0)) == tipoAtualizado.getIdTipo()) {
                String novaLinha = CsvUtils.csv(
                        String.valueOf(tipoAtualizado.getIdTipo()),
                        tipoAtualizado.getDescricao()
                );
                novasLinhas.add(novaLinha);
            } else {
                novasLinhas.add(linha);
            }
        }
        FileUtils.reescreverArquivo(CAMINHO, novasLinhas);
    }
}
