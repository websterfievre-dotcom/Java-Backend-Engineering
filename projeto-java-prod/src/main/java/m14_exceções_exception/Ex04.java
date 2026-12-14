package m14_exceções_exception;

public class Ex04 {

	public static void main(String[] args) {

		String numero = "44s";
		boolean somenteNumero = numero.matches("[0-9]+"); /* Regex */

		if (!somenteNumero) {
			throw new NumberFormatException("Erro: Conversão de letra para numero.");
		}

		int n = Integer.parseInt(numero);

		if (n <= 0) {
			throw new ArithmeticException("Erro: Divisão por zero.");
		}

		System.out.println(100 / n);

	}

}
