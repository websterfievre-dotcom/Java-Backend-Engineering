package carros;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public final class CadastroCarrosTeste {
    public static void main(String[] args) {
        String dois = executar("2\nFiat Uno\n10000,20\nHonda Fit\n20000.35\n");
        verificar(dois, "- Fiat Uno", "- Honda Fit", "Quantidade total: 2", "Soma dos preços: 30000,55");

        String erros = executar("51\n-1\nabc\n1\n \nCivic\n-3\nabc\n25\n");
        verificar(erros, "Digite um número inteiro de 0 a 50.", "Informe um nome não vazio:",
                "Preço inválido.", "- Civic", "Soma dos preços: 25,00");

        StringBuilder cheio = new StringBuilder("50\n");
        for (int i = 1; i <= 50; i++) {
            cheio.append("Modelo ").append(i).append("\n1,50\n");
        }
        verificar(executar(cheio.toString()), "- Modelo 50\n", "Quantidade total: 50", "Soma dos preços: 75,00");
        verificar(executar("0\n"), "Quantidade total: 0", "Soma dos preços: 0,00");
        verificar(executar("1\n"), "Cadastro interrompido.");
        System.out.println("5 cenários verificados com sucesso.");
    }

    private static String executar(String entrada) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (Scanner teclado = new Scanner(entrada);
             PrintStream saida = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            CadastroCarrosApp.executar(teclado, saida);
        }
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }

    private static void verificar(String saida, String... trechos) {
        for (String trecho : trechos) {
            if (!saida.contains(trecho)) {
                throw new AssertionError("Não encontrei na saída: " + trecho + "\n" + saida);
            }
        }
    }
}
