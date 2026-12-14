package m14_exceções_exception;

public class Ex03 {

	public static void main(String[] args) {

		try {

			int n = Integer.parseInt("44s");
			System.out.println(100 / n);

		} catch (NumberFormatException e) {
			System.out.println("Erro de conversão de letra para numero.");

		} catch (ArithmeticException e) {
			System.out.println("Erro de divisão por zero.");
		}

	}

}
