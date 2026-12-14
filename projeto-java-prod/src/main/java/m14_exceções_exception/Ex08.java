package m14_exceções_exception;

public class Ex08 {

	public static void main(String[] args) throws SaldoInsuficienteException {

		Conta conta = new Conta(500);
		conta.sacar(400);
		
		System.out.println("Saldo atual: " + conta.getSaldo());

	}

}
