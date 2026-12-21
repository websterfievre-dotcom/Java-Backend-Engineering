package carros;

import java.io.PrintStream;
import java.math.BigDecimal;
import java.util.NoSuchElementException;
import java.util.Scanner;

public final class CadastroCarrosApp {
    private static final int LIMITE = 50;

    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            executar(teclado, System.out);
        }
    }

    static void executar(Scanner teclado, PrintStream saida) {
        Carro[] carros = new Carro[LIMITE];

        try {
            int quantidade = lerQuantidade(teclado, saida);

            for (int i = 0; i < quantidade; i++) {
                saida.println("\nCarro " + (i + 1) + " de " + quantidade);
                saida.println("Nome do modelo:");
                String nome = teclado.nextLine().strip();
                while (nome.isEmpty()) {
                    saida.println("Informe um nome não vazio:");
                    nome = teclado.nextLine().strip();
                }
                BigDecimal preco = lerPreco(teclado, saida);
                carros[i] = new Carro(nome, preco);
            }

            exibirResumo(carros, quantidade, saida);
        } catch (NoSuchElementException e) {
            saida.println("Entrada encerrada. Cadastro interrompido.");
        }
    }

    private static int lerQuantidade(Scanner teclado, PrintStream saida) {
        while (true) {
            saida.println("Quantos carros deseja cadastrar? (0 a 50)");
            try {
                int quantidade = Integer.parseInt(teclado.nextLine().strip());
                if (quantidade >= 0 && quantidade <= LIMITE) {
                    return quantidade;
                }
            } catch (NumberFormatException e) {
                // Uma entrada inválida não encerra o programa.
            }
            saida.println("Digite um número inteiro de 0 a 50.");
        }
    }

    private static BigDecimal lerPreco(Scanner teclado, PrintStream saida) {
        while (true) {
            saida.println("Preço (ex.: 25000,50):");
            String entrada = teclado.nextLine().strip();
            if (entrada.matches("[0-9]+([,.][0-9]{1,2})?")) {
                return new BigDecimal(entrada.replace(',', '.'));
            }
            saida.println("Preço inválido. Use um valor não negativo, sem separador de milhares.");
        }
    }

    private static void exibirResumo(Carro[] carros, int quantidade, PrintStream saida) {
        BigDecimal total = BigDecimal.ZERO;
        saida.println("\nCarros cadastrados:");
        // As posições depois de quantidade ainda estão vazias.
        for (int i = 0; i < quantidade; i++) {
            saida.println("- " + carros[i].getNome());
            total = total.add(carros[i].getPreco());
        }
        saida.println("Quantidade total: " + quantidade);
        saida.println("Soma dos preços: " + total.setScale(2).toPlainString().replace('.', ','));
    }
}
