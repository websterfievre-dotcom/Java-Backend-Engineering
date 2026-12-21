package rh;

import java.io.PrintStream;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public final class Main {
    private static final DateTimeFormatter HORARIO = DateTimeFormatter
            .ofPattern("HH:mm").withResolverStyle(ResolverStyle.STRICT);

    private final PortalRH portal = new PortalRH();
    private final Scanner scanner;
    private final PrintStream saida;

    Main(Scanner scanner, PrintStream saida) {
        this.scanner = scanner;
        this.saida = saida;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new Main(scanner, System.out).executar();
        }
    }

    void executar() {
        saida.println("Bem-vindo ao Portal de RH!");
        while (true) {
            saida.println("""

                    1 - Cadastrar funcionário
                    2 - Listar funcionários
                    3 - Buscar funcionário por ID
                    4 - Remover funcionário por ID
                    5 - Registrar ponto
                    6 - Listar registros de um funcionário
                    0 - Sair""");
            try {
                switch (ler("Opção:")) {
                    case "1" -> cadastrar();
                    case "2" -> listar(portal.listar(), "Nenhum funcionário cadastrado.");
                    case "3" -> buscar();
                    case "4" -> {
                        portal.remover(lerId());
                        saida.println("Funcionário removido.");
                    }
                    case "5" -> registrarPonto();
                    case "6" -> listar(portal.listarPontos(lerId()), "Nenhum registro de ponto.");
                    case "0" -> {
                        saida.println("Até logo!");
                        return;
                    }
                    default -> saida.println("Opção inválida.");
                }
            } catch (NoSuchElementException e) {
                saida.println("Entrada encerrada.");
                return;
            } catch (DateTimeParseException e) {
                saida.println("Data ou horário inválido. Use AAAA-MM-DD e HH:mm.");
            } catch (NumberFormatException e) {
                saida.println("Informe um número inteiro válido.");
            } catch (IllegalArgumentException e) {
                saida.println(e.getMessage());
            }
        }
    }

    private void cadastrar() {
        int id = lerId();
        String nome = ler("Nome:");
        saida.println("1 - Gerente | 2 - Coordenador | 3 - Analista | 4 - Assistente | 5 - Estagiário");
        Funcionario funcionario = switch (ler("Cargo:")) {
            case "1" -> new Gerente(id, nome);
            case "2" -> new Coordenador(id, nome);
            case "3" -> new Analista(id, nome);
            case "4" -> new Assistente(id, nome);
            case "5" -> new Estagiario(id, nome);
            default -> throw new IllegalArgumentException("Cargo inválido.");
        };
        portal.adicionar(funcionario);
        saida.println("Funcionário cadastrado.");
    }

    private void buscar() {
        Funcionario funcionario = portal.buscar(lerId());
        saida.println(funcionario == null ? "Funcionário não encontrado." : funcionario);
    }

    private void registrarPonto() {
        int id = lerId();
        LocalDate data = LocalDate.parse(ler("Data (AAAA-MM-DD):"));
        LocalTime entrada = LocalTime.parse(ler("Entrada (HH:mm):"), HORARIO);
        LocalTime fim = LocalTime.parse(ler("Saída (HH:mm):"), HORARIO);
        saida.println("Ponto registrado: " + portal.registrar(id, data, entrada, fim));
    }

    private void listar(List<?> itens, String mensagemVazia) {
        if (itens.isEmpty()) saida.println(mensagemVazia);
        else itens.forEach(saida::println);
    }

    private int lerId() { return Integer.parseInt(ler("ID:")); }

    private String ler(String mensagem) {
        saida.println(mensagem);
        return scanner.nextLine().strip();
    }
}
