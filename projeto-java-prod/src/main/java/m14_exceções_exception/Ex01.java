package m14_exceções_exception;

public class Ex01 {

	public static void main(String[] args) {

		System.out.println("Início do programa");

		int resultado = 0;
		int a = 0;
		int b = 0;

		try {

			a = 10;
			b = 0;

			resultado = a / b;

		} catch (ArithmeticException e) {
			System.out.println("Erro: Divisão por zero: " + a + " / " + b);
		}

		System.out.println("O resultado da divisão é: " + resultado);

	}

}
