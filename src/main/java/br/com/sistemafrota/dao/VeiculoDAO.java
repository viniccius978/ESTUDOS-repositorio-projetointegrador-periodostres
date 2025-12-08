package br.com.sistemafrota.dao;

import br.com.sistemafrota.model.Veiculo;
import br.com.sistemafrota.utils.CsvUtils;
import br.com.sistemafrota.utils.FileUtils;
import br.com.sistemafrota.utils.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class VeiculoDAO {

    private static final String CAMINHO = "src/main/resources/data/veiculos.csv";

    public void salvar(Veiculo veiculo) {
        List<String> linhas = FileUtils.lerLinhas(CAMINHO);
        int novoId = IdGenerator.gerarProximoId(linhas);
        veiculo.setIdVeiculo(novoId);
        String linha = CsvUtils.csv(
                String.valueOf(veiculo.getIdVeiculo()),
                veiculo.getPlaca(),
                veiculo.getMarca(),
                veiculo.getModelo(),
                String.valueOf(veiculo.getAnoFabricacao()),
                String.valueOf(veiculo.isAtivo())
        );
        FileUtils.adicionarLinha(CAMINHO, linha);
    }

    public List<Veiculo> listar() {
        List<Veiculo> lista = new ArrayList<>();
        List<String> linhas = FileUtils.lerLinhas(CAMINHO);
        for (String linha : linhas) {
            if (linha.trim().isEmpty()) continue; // Ignora linhas vazias
            List<String> c = CsvUtils.parseLinha(linha);
            Veiculo v = new Veiculo(
                    Integer.parseInt(c.get(0)),
                    c.get(1),
                    c.get(2),
                    c.get(3),
                    Integer.parseInt(c.get(4)),
                    Boolean.parseBoolean(c.get(5))
            );
            lista.add(v);
        }
        return lista;
    }

    public void atualizar(Veiculo veiculo) {
        List<String> linhas = new ArrayList<>();
        for (Veiculo v : listar()) {
            if (v.getIdVeiculo() == veiculo.getIdVeiculo()) {
                linhas.add(toCsvLine(veiculo));
            } else {
                linhas.add(toCsvLine(v));
            }
        }
        FileUtils.reescreverArquivo(CAMINHO, linhas);
    }

    public void excluir(int idVeiculo) {
        List<String> linhas = new ArrayList<>();
        for (Veiculo v : listar()) {
            if (v.getIdVeiculo() != idVeiculo) {
                linhas.add(toCsvLine(v));
            }
        }
        FileUtils.reescreverArquivo(CAMINHO, linhas);
    }

    public List<Veiculo> listarAtivos() {
        List<Veiculo> ativos = new ArrayList<>();
        for (Veiculo v : listar()) {
            if (v.isAtivo()) {
                ativos.add(v);
            }
        }
        return ativos;
    }

    public List<Veiculo> listarInativos() {
        List<Veiculo> inativos = new ArrayList<>();
        for (Veiculo v : listar()) {
            if (!v.isAtivo()) {
                inativos.add(v);
            }
        }
        return inativos;
    }

    private String toCsvLine(Veiculo veiculo) {
        return CsvUtils.csv(
                String.valueOf(veiculo.getIdVeiculo()),
                veiculo.getPlaca(),
                veiculo.getMarca(),
                veiculo.getModelo(),
                String.valueOf(veiculo.getAnoFabricacao()),
                String.valueOf(veiculo.isAtivo())
        );
    }
}
