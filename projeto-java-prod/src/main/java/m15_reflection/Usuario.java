package m15_reflection;

public class Usuario {

	private Long id = 1L;;
	private String nome = "Alex";
	private Integer idade;
	
	public void setIdade(Integer idade) {
		this.idade = idade;
	}
	
	public Integer getIdade() {
		return idade;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
	
	@Executar
	public void imprimir() {
		System.out.println("Id: " + id);
		System.out.println("Nome: " + nome);
		System.out.println("Idade: " + idade);
	}
	
	
	@Executar
	public void validar() {
		System.out.println("validando");
	}

}
