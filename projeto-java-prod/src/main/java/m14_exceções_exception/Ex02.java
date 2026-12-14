package m14_exceções_exception;

public class Ex02 {

	public static void main(String[] args) {

		System.out.println("Início do programa");

		int resultado = 0;
		int a = 10;
		int b = 1;

		if (b <= 0) {
			throw new ArithmeticException("Erro: Divisão por zero: " + a + " / " + b);
		}

		resultado = a / b;

		System.out.println("O resultado da divisão é: " + resultado);

	}

}
