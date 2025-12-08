package br.com.sistemafrota.model;

//Representa um tipo de despesa do sistema. Exemplo: Combustível, IPVA, Manutenção, Multa etc.

public class TipoDespesa {

    // Identificador interno do tipo de despesa
    private int idTipo;

    // Nome/descrição do tipo
    private String descricao;

    //Construtor vazio — usado pelo DAO e frameworks.

    public TipoDespesa() {}

    //Construtor completo — usado quando carregamos o CSV

    public TipoDespesa(int idTipo, String descricao) {
        this.idTipo = idTipo;
        this.descricao = descricao;
    }

    // GETTERS E SETTERS

    public int getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(int idTipo) {
        this.idTipo = idTipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    //Exibição amigável — aparece no combo da interface ou logs.
    @Override
    public String toString() {
        return descricao;
    }
}




