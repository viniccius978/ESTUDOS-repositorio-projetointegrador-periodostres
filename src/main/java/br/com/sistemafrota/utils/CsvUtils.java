package br.com.sistemafrota.utils;

import java.util.Arrays;
import java.util.List;

//Classe utilitária responsável por operações simples de CSV

public class CsvUtils {

    //Converte uma linha CSV em lista de Strings. Exemplo: "1;ABC1234;Fiat;Uno" → ["1", "ABC1234", "Fiat", "Uno"]

    public static List<String> parseLinha(String linha) {
        return Arrays.asList(linha.split(";"));
    }

    //Junta valores em formato CSV com ";".Exemplo: csv("1", "ABC1234", "Fiat") → "1;ABC1234;Fiat"

    public static String csv(String... campos) {
        return String.join(";", campos);
    }
}
