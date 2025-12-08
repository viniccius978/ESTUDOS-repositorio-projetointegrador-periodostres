package br.com.sistemafrota.model;

import java.time.LocalDate;

//Representa uma movimentação financeira associada a um veículo. Pode ser: multa, combustível, manutenção, IPVA, etc.

public class Movimentacao {

    // Identificador único da movimentação
    private int idMov;

    // ID do veículo associado à movimentação
    private int idVeiculo;

    // ID do tipo de despesa (combustível, multa, etc.)
    private int idTipo;

    // Descrição livre (ex: "Troca de óleo", "Abastecimento")
    private String descricao;

    // Data da movimentação
    private LocalDate data;

    // Valor gasto
    private double valor;

    //Construtor vazio — importante para DAO e frameworks.
    public Movimentacao() {}

    //Construtor completo — carrega o CSV.
    public Movimentacao(int idMov, int idVeiculo, int idTipo, String descricao, LocalDate data, double valor) {
        this.idMov = idMov;
        this.idVeiculo = idVeiculo;
        this.idTipo = idTipo;
        this.descricao = descricao;
        this.data = data;
        this.valor = valor;
    }

    // GETTERS E SETTERS

    public int getIdMov() {
        return idMov;
    }

    public void setIdMov(int idMov) {
        this.idMov = idMov;
    }

    public int getIdVeiculo() {
        return idVeiculo;
    }

    public void setIdVeiculo(int idVeiculo) {
        this.idVeiculo = idVeiculo;
    }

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

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    //toString amigável — útil para tabelas e debugging.

    @Override
    public String toString() {
        return descricao + " - R$ " + valor + " (" + data + ")";
    }
}