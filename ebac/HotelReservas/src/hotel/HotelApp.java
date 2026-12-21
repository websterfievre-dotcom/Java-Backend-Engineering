package hotel;

import java.io.PrintStream;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class HotelApp {
    private final Scanner entrada;
    private final PrintStream saida;
    private final ControleReservas controle = new ControleReservas();

    public HotelApp(Scanner entrada, PrintStream saida) {
        this.entrada = entrada;
        this.saida = saida;
    }

    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            new HotelApp(entrada, System.out).executar();
        }
    }

    public void executar() {
        this.saida.println("Bem-vindo ao sistema de reservas do hotel!");
        while (true) {
            mostrarMenu();
            if (!this.entrada.hasNextLine()) {
                return;
            }

            String opcao = this.entrada.nextLine().strip();
            try {
                switch (opcao) {
                    case "1" -> cadastrar();
                    case "2" -> listar();
                    case "3" -> buscar();
                    case "4" -> ordenar();
                    case "5" -> {
                        this.saida.println("Até logo!");
                        return;
                    }
                    default -> this.saida.println("Opção inválida. Escolha de 1 a 5.");
                }
            } catch (NoSuchElementException e) {
                this.saida.println("Entrada encerrada.");
                return;
            } catch (NumberFormatException e) {
                this.saida.println("Digite dias como número inteiro e diária como número decimal.");
            } catch (IllegalArgumentException e) {
                this.saida.println(e.getMessage());
            }
        }
    }

    private void mostrarMenu() {
        this.saida.println();
        this.saida.println("1. Nova reserva");
        this.saida.println("2. Listar reservas");
        this.saida.println("3. Buscar por nome do hóspede");
        this.saida.println("4. Ordenar por dias (maior para menor)");
        this.saida.println("5. Sair");
        this.saida.print("Opção: ");
    }

    private void cadastrar() {
        if (this.controle.estaCheio()) {
            this.saida.println("Capacidade de 10 reservas atingida.");
            return;
        }
        String nome = perguntar("Nome do hóspede: ");
        String quarto = perguntar("Tipo de quarto: ");
        int dias = Integer.parseInt(perguntar("Número de dias: "));
        String diariaDigitada = perguntar("Valor da diária (sem separador de milhar): ");
        if (!diariaDigitada.matches("[+-]?[0-9]+([.,][0-9]+)?")) {
            throw new NumberFormatException();
        }
        double diaria = Double.parseDouble(diariaDigitada.replace(',', '.'));
        this.controle.adicionar(new Reserva(nome, quarto, dias, diaria));
        this.saida.println("Reserva cadastrada.");
    }

    private void listar() {
        if (this.controle.getQuantidade() == 0) {
            this.saida.println("Nenhuma reserva cadastrada.");
            return;
        }
        for (int i = 0; i < this.controle.getQuantidade(); i++) {
            this.saida.println(this.controle.getReserva(i));
        }
    }

    private void buscar() {
        String termo = perguntar("Parte do nome do hóspede: ");
        if (termo.isBlank()) {
            this.saida.println("Informe parte do nome para buscar.");
            return;
        }
        Reserva[] encontrados = this.controle.buscarPorNome(termo);
        if (encontrados.length == 0) {
            this.saida.println("Nenhuma reserva encontrada.");
        }
        for (Reserva reserva : encontrados) {
            this.saida.println(reserva);
        }
    }

    private void ordenar() {
        this.controle.ordenarPorDiasDecrescente();
        listar();
    }

    private String perguntar(String mensagem) {
        this.saida.print(mensagem);
        return this.entrada.nextLine().strip();
    }
}
