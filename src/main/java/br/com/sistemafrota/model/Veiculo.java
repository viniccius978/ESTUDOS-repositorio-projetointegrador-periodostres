package br.com.sistemafrota.model;

public class Veiculo {

    //Componentes de um Veiculo

    private int idVeiculo;

    private String placa;

    private String marca;

    private String modelo;

    private int anoFabricacao;

    private boolean ativo;

    //Construtor vazio — necessário para frameworks, DAOs e criação via setters./

    public Veiculo() {}

    //Construtor completo, que será utilizado quando carregamos os dados do CSV.

    public Veiculo(int idVeiculo, String placa, String marca, String modelo, int ano, boolean ativo) {
        this.idVeiculo = idVeiculo;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anoFabricacao = ano;
        this.ativo = ativo;

    }
        //GETTERS E SETTERS

        public int getIdVeiculo () {
            return idVeiculo;
        }

        public void setIdVeiculo ( int idVeiculo){
            this.idVeiculo = idVeiculo;
        }

        public String getPlaca () {
            return placa;
        }

        public void setPlaca ( String placa){
            this.placa = placa;
        }

        public String getMarca () {
            return marca;
        }

        public void setMarca ( String marca){
            this.marca = marca;
        }

        public String getModelo () {
            return modelo;
        }

        public void setModelo ( String modelo){
            this.modelo = modelo;
        }

        public int getAnoFabricacao () {
            return anoFabricacao;
        }

        public void setAnoFabricacao ( int anoFabricacao){
            this.anoFabricacao = anoFabricacao;
        }

        public boolean isAtivo () {
            return ativo;
        }

        public void setAtivo (boolean ativo){
            this.ativo = ativo;
        }

    //toString usado geralmente em listas (ComboBox, tabelas, prints etc)

    @Override
    public String toString() {
        return placa + " (" + marca + " - " + modelo + ")";
    }

}