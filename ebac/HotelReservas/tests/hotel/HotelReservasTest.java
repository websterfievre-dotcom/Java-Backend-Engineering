package hotel;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class HotelReservasTest {
    private static int aprovados;

    public static void main(String[] args) {
        Reserva ana = new Reserva("Ana Lima", "Standard", 3, 150);
        verificar(ana.calcularValorTotal() == 450, "calcula o preço total");
        verificar(ana.toString().contains("Total: 450,00"), "formata o total em toString");
        rejeitar(() -> new Reserva("Ana", "Standard", 0, 150), "rejeita estadia de zero dias");
        rejeitar(() -> ana.setValorDiaria(0), "rejeita diária zero");
        rejeitar(() -> ana.setValorDiaria(Double.NaN), "rejeita diária inválida");

        ControleReservas controle = new ControleReservas();
        controle.ordenarPorDiasDecrescente();
        verificar(controle.getQuantidade() == 0, "ordena vetor vazio");
        controle.adicionar(ana);
        controle.adicionar(new Reserva("Bruno Lima", "Luxo", 5, 230));
        controle.adicionar(new Reserva("Camila", "Standard", 2, 150));
        verificar(controle.buscarPorNome("lImA").length == 2, "busca parcial sem distinguir maiúsculas");
        verificar(controle.buscarPorNome("Carlos").length == 0, "não retorna resultado inexistente");
        controle.ordenarPorDiasDecrescente();
        verificar(controle.getReserva(0).getNumeroDias() == 5
                && controle.getReserva(1).getNumeroDias() == 3
                && controle.getReserva(2).getNumeroDias() == 2, "ordena só posições preenchidas");
        for (int i = 3; i < 10; i++) {
            controle.adicionar(new Reserva("Hóspede " + i, "Standard", 1, 100));
        }
        verificar(!controle.adicionar(ana) && controle.getQuantidade() == 10, "respeita capacidade de 10");

        String saida = executar("2\n0\n1\nAna Lima\nStandard\n3\n150,00\n"
                + "1\nBruno Lima\nLuxo\n5\n200.00\n3\nLIMA\n4\n5\n");
        verificar(saida.contains("Nenhuma reserva cadastrada.") && saida.contains("Opção inválida.")
                && saida.contains("Total: 450,00") && saida.contains("Até logo!"), "executa fluxo do menu");
        verificar(saida.lastIndexOf("Hóspede: Bruno Lima") < saida.lastIndexOf("Hóspede: Ana Lima"),
                "mostra a reserva mais longa primeiro");
        verificar(executar("1\nAna\nLuxo\n0\n150\n2\n5\n").contains("Nenhuma reserva cadastrada."),
                "menu não adiciona reserva inválida");

        System.out.println(aprovados + " verificações aprovadas.");
    }

    private static String executar(String dados) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (Scanner scanner = new Scanner(dados);
                PrintStream saida = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            new HotelApp(scanner, saida).executar();
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }

    private static void rejeitar(Runnable acao, String descricao) {
        try {
            acao.run();
        } catch (IllegalArgumentException e) {
            aprovados++;
            return;
        }
        throw new AssertionError(descricao);
    }

    private static void verificar(boolean condicao, String descricao) {
        if (!condicao) {
            throw new AssertionError(descricao);
        }
        aprovados++;
    }
}
