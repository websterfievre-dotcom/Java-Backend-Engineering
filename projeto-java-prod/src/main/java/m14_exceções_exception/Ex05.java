package m14_exceções_exception;

import java.util.Scanner;

public class Ex05 {

	public static void main(String[] args) {
		Scanner sc = null;
		try {
			sc = new Scanner(System.in);
		} finally { 			/*Sempre será chamado o que estiver dentro do finally*/
			sc.close();		/* sempre tem que ser chamado */
			System.out.println("Fim do programa");
		}

	}

}
