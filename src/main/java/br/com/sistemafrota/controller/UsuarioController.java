package br.com.sistemafrota.controller;

import br.com.sistemafrota.model.Usuario;
import br.com.sistemafrota.utils.FileUtils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class UsuarioController {
    private final List<Usuario> usuarios = new ArrayList<>();
    private static final String FILE_PATH = "src/main/resources/data/usuarios.csv";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public UsuarioController() {
        carregarUsuarios();
        // Garante que o usuário admin exista se o arquivo estiver vazio
        if (usuarios.isEmpty()) {
            usuarios.add(new Usuario("Admin", "000.000.000-00", LocalDate.now(), "admin", "admin"));
            salvarUsuarios();
        }
    }

    // Carrega os usuários do arquivo CSV para a lista em memória.
    private void carregarUsuarios() {
        try {
            List<String> lines = FileUtils.lerLinhas(FILE_PATH);
            usuarios.clear();
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] values = line.split(",");
                if (values.length == 5) {
                    usuarios.add(new Usuario(values[0], values[1], LocalDate.parse(values[2], DATE_FORMATTER), values[3], values[4]));
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao carregar usuários do CSV: " + e.getMessage());
        }
    }

    // Salva a lista de usuários em memória para o arquivo CSV.
    private void salvarUsuarios() {
        try {
            List<String> lines = usuarios.stream()
                    .map(u -> String.join(",", u.getNome(), u.getCpf(), u.getDataNascimento().format(DATE_FORMATTER), u.getUsuario(), u.getSenha()))
                    .collect(Collectors.toList());
            FileUtils.reescreverArquivo(FILE_PATH, lines);
        } catch (Exception e) {
            System.err.println("Erro ao salvar usuários no CSV: " + e.getMessage());
        }
    }

    // Autentica um usuário com base no nome de usuário e senha.
    public Usuario autenticar(String usuario, String senha) {
        return usuarios.stream()
                .filter(u -> u.getUsuario().equals(usuario) && u.getSenha().equals(senha))
                .findFirst()
                .orElse(null);
    }

    // Cadastra um novo usuário, se o usuário ou CPF já não existirem.
    public boolean cadastrar(String nome, String cpf, LocalDate dataNascimento, String usuario, String senha) {
        boolean existe = usuarios.stream().anyMatch(u -> u.getUsuario().equals(usuario) || u.getCpf().equals(cpf));
        if (existe) {
            return false;
        }
        usuarios.add(new Usuario(nome, cpf, dataNascimento, usuario, senha));
        salvarUsuarios();
        return true;
    }

    // Atualiza os dados de um usuário existente.
    public boolean atualizar(String cpfOriginal, String nome, String cpfNovo, LocalDate dataNascimento, String usuario, String senha) {
        Optional<Usuario> usuarioOpt = usuarios.stream().filter(u -> u.getCpf().equals(cpfOriginal)).findFirst();
        if (usuarioOpt.isPresent()) {
            boolean conflito = usuarios.stream()
                .anyMatch(u -> !u.getCpf().equals(cpfOriginal) && (u.getCpf().equals(cpfNovo) || u.getUsuario().equals(usuario)));
            if (conflito) return false;

            Usuario u = usuarioOpt.get();
            u.setNome(nome);
            u.setCpf(cpfNovo);
            u.setDataNascimento(dataNascimento);
            u.setUsuario(usuario);
            if (senha != null && !senha.isEmpty()) {
                u.setSenha(senha);
            }
            salvarUsuarios();
            return true;
        }
        return false;
    }

    // Exclui um usuário com base no CPF.
    public void excluir(String cpf) {
        boolean removed = usuarios.removeIf(u -> u.getCpf().equals(cpf));
        if (removed) {
            salvarUsuarios();
        }
    }

    // Retorna uma lista não modificável de todos os usuários.
    public List<Usuario> getUsuarios() {
        return Collections.unmodifiableList(usuarios);
    }
}
