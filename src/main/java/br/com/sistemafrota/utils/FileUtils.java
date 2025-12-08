package br.com.sistemafrota.utils;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe utilitária para operações de arquivo:
 * - Criar arquivo se não existir
 * - Ler linhas
 * - Escrever linhas
 * - Reescrever arquivo inteiro
 */
public class FileUtils {

    //Garante que o arquivo existe. Caso não exista, cria automaticamente.

    public static void criarArquivoSeNaoExistir(String caminho) {
        try {
            File arquivo = new File(caminho);
            if (!arquivo.exists()) {
                arquivo.getParentFile().mkdirs();
                arquivo.createNewFile();
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao criar arquivo: " + caminho, e);
        }
    }

    //Lê todas as linhas de um arquivo e retorna como lista.

    public static List<String> lerLinhas(String caminho) {
        criarArquivoSeNaoExistir(caminho);

        try {
            return Files.readAllLines(Paths.get(caminho));

        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler arquivo: " + caminho, e);
        }
    }

    //Adiciona uma nova linha ao arquivo (modo append).

    public static void adicionarLinha(String caminho, String linha) {
        criarArquivoSeNaoExistir(caminho);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(caminho, true))) {
            writer.write(linha);
            writer.newLine();

        } catch (IOException e) {
            throw new RuntimeException("Erro ao adicionar linha no arquivo: " + caminho, e);
        }
    }

    //Reescreve o arquivo inteiro com novas linhas.

    public static void reescreverArquivo(String caminho, List<String> linhas) {
        criarArquivoSeNaoExistir(caminho);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(caminho, false))) {

            for (String linha : linhas) {
                writer.write(linha);
                writer.newLine();
            }

        } catch (IOException e) {
            throw new RuntimeException("Erro ao reescrever arquivo: " + caminho, e);
        }
    }
}
