import br.com.sistemafrota.controller.MovimentacaoController;
import br.com.sistemafrota.controller.RelatorioController;
import br.com.sistemafrota.controller.TipoDespesaController;
import br.com.sistemafrota.controller.VeiculoController;
import br.com.sistemafrota.model.TipoDespesa;
import br.com.sistemafrota.model.Veiculo;

import java.time.LocalDate;
import java.util.List;

/**
 * Classe principal para TESTE do backend em modo standalone.
 *
 * IMPORTANTE:
 * - Essa classe NÃO faz parte da View (Swing).
 * - Ela serve apenas para validar se os DAOs, Controllers e Utils estão ok.
 * - Pode ser usada para gerar dados iniciais nos CSVs.
 */
public class MainApp {

    public static void main(String[] args) {

        System.out.println("===========================================");
        System.out.println("     TESTE DO BACKEND – SISTEMA FROTA");
        System.out.println("===========================================\n");

        // Inicializando controllers
        VeiculoController veiculoController = new VeiculoController();
        TipoDespesaController tipoController = new TipoDespesaController();
        MovimentacaoController movController = new MovimentacaoController();
        RelatorioController relatorioController = new RelatorioController();

        // ----------------------------------------
        // 1. CADASTRO DE TIPOS DE DESPESA
        // ----------------------------------------
        System.out.println("🔵 Cadastrando Tipos de Despesa...");

        tipoController.cadastrar("Combustível");
        tipoController.cadastrar("IPVA");
        tipoController.cadastrar("Multa");
        tipoController.cadastrar("Manutenção");

        List<TipoDespesa> tipos = tipoController.listarTodos();
        System.out.println("Tipos cadastrados:");
        tipos.forEach(System.out::println);


        // ----------------------------------------
        // 2. CADASTRO DE VEÍCULOS
        // ----------------------------------------
        System.out.println("\n🔵 Cadastrando Veículos...");

        veiculoController.cadastrar("ABC1234", "Fiat", "Uno", 2010, true);
        veiculoController.cadastrar("XYZ9876", "Volkswagen", "Gol", 2016, true);
        veiculoController.cadastrar("DEF4321", "Fiat", "Strada", 2018, false);

        List<Veiculo> veiculos = veiculoController.listarTodos();
        System.out.println("Veículos cadastrados:");
        veiculos.forEach(System.out::println);


        // ----------------------------------------
        // 3. REGISTRAR MOVIMENTAÇÕES
        // ----------------------------------------
        System.out.println("\n🔵 Registrando Movimentações...");

        movController.registrar(
                1,
                1,
                "Abastecimento completo",
                LocalDate.of(2024, 4, 3),
                250.00
        );

        movController.registrar(
                1,
                3,
                "Multa por velocidade",
                LocalDate.of(2024, 4, 10),
                180.00
        );

        movController.registrar(
                2,
                1,
                "Abastecimento Gol",
                LocalDate.of(2024, 4, 15),
                220.00
        );

        movController.registrar(
                2,
                2,
                "IPVA anual",
                LocalDate.of(2024, 1, 20),
                900.00
        );

        System.out.println("Movimentações registradas com sucesso!");


        // ----------------------------------------
        // 4. RELATÓRIOS DO SISTEMA
        // ----------------------------------------
        System.out.println("\n===========================================");
        System.out.println("              🔶 RELATÓRIOS");
        System.out.println("===========================================\n");

        // Relatório: despesas por veículo
        System.out.println("🔸 Despesas do veículo 1 (Uno):");
        relatorioController.despesasPorVeiculo(1).forEach(System.out::println);

        // Total frota no mês
        System.out.println("\n🔸 Total da frota em Abril/2024:");
        System.out.println("R$ " + relatorioController.totalFrotaMes(4, 2024));

        // Total combustível
        System.out.println("\n🔸 Total de combustível (Abril/2024):");
        System.out.println("R$ " + relatorioController.totalCombustivel(4, 2024));

        // Total IPVA
        System.out.println("\n🔸 Total de IPVA (2024):");
        System.out.println("R$ " + relatorioController.totalIPVA(2024));

        // Veículos inativos
        System.out.println("\n🔸 Veículos inativos:");
        veiculoController.listarInativos().forEach(System.out::println);

        // Multas por veículo
        System.out.println("\n🔸 Multas do veículo 1 (Ano 2024):");
        relatorioController.multasPorVeiculoAno(1, 2024).forEach(System.out::println);


        // ----------------------------------------
        // FINALIZAÇÃO
        // ----------------------------------------
        System.out.println("\n===========================================");
        System.out.println("      ✔ BACKEND TESTADO COM SUCESSO!");
        System.out.println("===========================================\n");
    }
}