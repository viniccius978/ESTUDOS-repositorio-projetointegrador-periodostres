package br.com.sistemafrota.controller;

import br.com.sistemafrota.dao.TipoDespesaDAO;
import br.com.sistemafrota.model.TipoDespesa;

import java.util.List;

// Controller responsável pelos Tipos de Despesa. Garante que não haja duplicidade e valida dados.

public class TipoDespesaController {

    private TipoDespesaDAO dao = new TipoDespesaDAO();

    // Cadastra um tipo de despesa com validação.

    public void cadastrar(String descricao) {

        if (descricao == null || descricao.isBlank())
            throw new RuntimeException("Descrição não pode ser vazia.");

        // Impedir duplicidade
        for (TipoDespesa t : dao.listar()) {
            if (t.getDescricao().equalsIgnoreCase(descricao)) {
                throw new RuntimeException("Tipo de despesa já existe.");
            }
        }



        TipoDespesa novo = new TipoDespesa(0, descricao);
        dao.salvar(novo);
    }

    // Lista todos os tipos.

    public List<TipoDespesa> listarTodos() {
        return dao.listar();
    }

    // Retorna por ID.

    public TipoDespesa buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    // Retorna por descrição (nome).

    public TipoDespesa buscarPorDescricao(String desc) {
        return dao.buscarPorDescricao(desc);
    }

    public void deletar(int id) {
        dao.deletar(id);
    }

    public void atualizar(TipoDespesa tipo) {
        if (tipo.getDescricao() == null || tipo.getDescricao().isBlank()) {
            throw new RuntimeException("Descrição não pode ser vazia.");
        }
        dao.atualizar(tipo);
    }
}
