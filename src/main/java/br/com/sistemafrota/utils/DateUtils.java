package br.com.sistemafrota.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

//Classe utilitária para conversão e formatação de datas.

public class DateUtils {

    // Formato padrão usado no CSV
    public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    /* Converte String do CSV para LocalDate.
       Ex: "15/03/2024" → LocalDate.of(2024, 3, 15) */

    public static LocalDate stringParaData(String texto) {
        return LocalDate.parse(texto, FORMATTER);
    }

    /* Converte LocalDate para String do CSV.
     * Ex: LocalDate.of(2024, 3, 15) → "15/03/2024" */

    public static String dataParaString(LocalDate data) {
        return data.format(FORMATTER);
    }
}
