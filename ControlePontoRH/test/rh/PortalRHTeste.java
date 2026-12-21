package rh;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

public final class PortalRHTeste {
    private static final LocalDate DIA = LocalDate.of(2026, 12, 21);

    public static void main(String[] args) {
        PortalRH portal = new PortalRH();
        portal.adicionar(new Gerente(1, "Ana"));
        portal.adicionar(new Estagiario(2, "Beto"));
        portal.adicionar(new Analista(3, "Clara"));
        portal.adicionar(new Assistente(4, "Daniel"));
        portal.adicionar(new Coordenador(5, "Elisa"));

        verificar(portal.listar().size() == 5, "Cadastrar e listar os cinco cargos");
        verificar(portal.buscar(3).getNome().equals("Clara"), "Buscar funcionário pelo ID");
        recusar("Já existe", () -> portal.adicionar(new Analista(3, "Outro")));
        recusar("ID deve ser positivo", () -> new Analista(0, "Outro"));
        recusar("Informe o nome", () -> new Analista(9, " "));
        recusar("Gerente não bate ponto", () -> registrar(portal, 1, "08:00", "17:00"));
        recusar("Estagiário não bate ponto", () -> registrar(portal, 2, "08:00", "17:00"));
        recusar("não encontrado", () -> registrar(portal, 99, "08:00", "17:00"));
        recusar("mesmo dia", () -> registrar(portal, 3, "10:00", "09:00"));
        recusar("mesmo dia", () -> registrar(portal, 3, "10:00", "10:00"));
        recusar("entre 06:00 e 22:00", () -> registrar(portal, 3, "05:59", "15:00"));
        recusar("entre 06:00 e 22:00", () -> registrar(portal, 3, "12:00", "22:01"));
        recusar("1 hora de almoço", () -> registrar(portal, 3, "08:00", "08:59"));
        recusar("3 horas extras", () -> registrar(portal, 3, "06:00", "18:01"));
        recusar("3 horas extras", () -> registrar(portal, 4, "06:00", "18:01"));
        recusar("5 horas extras", () -> registrar(portal, 5, "06:00", "20:01"));

        RegistroPonto normal = registrar(portal, 3, "08:00", "17:00");
        verificar(normal.getTotalTrabalhado().equals(Duration.ofHours(8)), "Descontar o almoço");
        verificar(normal.getHorasExtras().isZero(), "Jornada normal sem horas extras");
        verificar(registrar(portal, 4, "06:00", "18:00").getHorasExtras().equals(Duration.ofHours(3)),
                "Assistente pode registrar exatamente 3h extras às 06:00");
        verificar(registrar(portal, 5, "08:00", "22:00").getHorasExtras().equals(Duration.ofHours(5)),
                "Coordenador pode registrar exatamente 5h extras até as 22:00");
        recusar("nessa data", () -> registrar(portal, 3, "08:00", "17:00"));
        RegistroPonto curto = portal.registrar(3, DIA.plusDays(1), LocalTime.of(8, 0), LocalTime.of(15, 0));
        verificar(curto.getHorasExtras().isZero(), "Jornada curta não gera hora extra negativa");
        verificar(portal.listarPontos(3).equals(List.of(normal, curto)), "Listar exclusivamente os pontos do ID");

        portal.remover(3);
        verificar(portal.buscar(3) == null && portal.listar().size() == 4, "Remover pelo ID");
        recusar("não encontrado", () -> portal.listarPontos(3));
        portal.adicionar(new Analista(3, "Nova"));
        verificar(portal.listarPontos(3).isEmpty(), "Remoção limpa os pontos do ID");

        testarMenu();
        System.out.println("Todos os testes do Portal RH passaram.");
    }

    private static void testarMenu() {
        String roteiro = """
                1
                7
                Maria Costa
                3
                1
                abc
                5
                7
                2026-02-30
                5
                7
                2026-12-21
                24:00
                5
                7
                2026-12-21
                08:00
                17:00
                6
                7
                2
                3
                7
                4
                7
                3
                7
                0
                """;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (Scanner scanner = new Scanner(roteiro);
             PrintStream saida = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            new Main(scanner, saida).executar();
        }
        String texto = buffer.toString(StandardCharsets.UTF_8);
        for (String esperado : List.of("Bem-vindo", "Funcionário cadastrado", "número inteiro válido",
                "Data ou horário inválido", "Ponto registrado:", "2026-12-21 | 08:00–17:00",
                "Trabalhadas: 8h00 | Extras: 0h00", "Maria Costa | Analista",
                "Funcionário removido", "Funcionário não encontrado", "Até logo")) {
            verificar(texto.contains(esperado), "Fluxo do menu: " + esperado);
        }
    }

    private static RegistroPonto registrar(PortalRH portal, int id, String entrada, String saida) {
        return portal.registrar(id, DIA, LocalTime.parse(entrada), LocalTime.parse(saida));
    }

    private static void recusar(String mensagem, Runnable acao) {
        try {
            acao.run();
        } catch (IllegalArgumentException e) {
            verificar(e.getMessage().contains(mensagem), "Mensagem esperada: " + mensagem);
            return;
        }
        throw new AssertionError("Validação não executada: " + mensagem);
    }

    private static void verificar(boolean condicao, String mensagem) {
        if (!condicao) throw new AssertionError(mensagem);
    }
}
