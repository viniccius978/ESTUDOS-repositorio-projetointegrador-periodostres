package br.com.sistemafrota.utils;

import java.util.List;

/*
 * Classe utilitária responsável por gerar IDs incrementais com base na última linha do arquivo.
 * Cada DAO chama isso ao salvar um novo registro.
 */
public class IdGenerator {

    /*
     * Retorna o próximo ID para um arquivo CSV.
     * Funciona assim:
     * - se o arquivo estiver vazio: retorna 1
     * - caso contrário, pega o último ID e soma +1
     */

    public static int gerarProximoId(List<String> linhas) {

        // Se não há nenhuma linha, ID começa em 1
        if (linhas.isEmpty()) {
            return 1;
        }

        try {
            // Última linha do arquivo
            String ultimaLinha = linhas.get(linhas.size() - 1);

            // Primeiro item da linha é o ID
            String primeiroCampo = ultimaLinha.split(";")[0];

            int ultimoId = Integer.parseInt(primeiroCampo);

            return ultimoId + 1;

        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar ID automático.", e);
        }
    }
}
