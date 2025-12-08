package br.com.sistemafrota.controller;

import br.com.sistemafrota.dao.VeiculoDAO;
import br.com.sistemafrota.model.Veiculo;

import java.util.List;

//Controller responsável pelas regras de negócio relacionadas a veículos. Ele valida dados, impede duplicidade e conversa com o DAO.

public class VeiculoController {

    private VeiculoDAO dao = new VeiculoDAO();

    //Cadastra um novo veículo com validações.

    public void cadastrar(String placa, String marca, String modelo, int ano, boolean ativo) {

        // Validação básica
        if (placa == null || placa.isBlank())
            throw new RuntimeException("Placa não pode ser vazia.");

        if (marca == null || marca.isBlank())
            throw new RuntimeException("Marca não pode ser vazia.");

        if (modelo == null || modelo.isBlank())
            throw new RuntimeException("Modelo não pode ser vazio.");

        if (ano < 1900 || ano > 2100)
            throw new RuntimeException("Ano inválido.");

        // Verificar duplicidade de placa
        for (Veiculo v : dao.listar()) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                throw new RuntimeException("Já existe um veículo com essa placa.");
            }
        }

        // Criar objeto
        Veiculo novo = new Veiculo(0, placa, marca, modelo, ano, ativo);

        // Persistir
        dao.salvar(novo);
    }

    // Atualiza os dados de um veículo.

    public void atualizar(Veiculo v) {
        // Adicionar validações aqui seria uma boa prática
        dao.atualizar(v);
    }

    // Exclui um veículo.
    public void excluir(int idVeiculo) {
        // Adicionar validações (ex: não excluir veículo com movimentações) seria uma boa prática
        dao.excluir(idVeiculo);
    }

    // Retorna todos os veículos.

    public List<Veiculo> listarTodos() {
        return dao.listar();
    }

    // Retorna apenas veículos ativos.
    public List<Veiculo> listarAtivos() {
        return dao.listarAtivos();
    }

    // Retorna veículos inativos.
    public List<Veiculo> listarInativos() {
        return dao.listarInativos();
    }
}
