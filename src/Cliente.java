// Abstração Cliente: Responsável por dados pessoais
// como nome, CPF, telefone
public class Cliente {

	// Atributos do Cliente
	private String nome;
	private long cpf;
	private int telefone;

	// Construtor de novo Cliente com os dados pessoais
	public Cliente(String nome, long cpf, int telefone) {
		this.nome = nome;
		this.cpf = cpf;
		this.telefone = telefone;
	}

	// Métodos Getters dos atributos
	public String getNome() {
		return nome;
	}

	public long getCpf() {
		return cpf;
	}

	public int getTelefone() {
		return telefone;
	}

	// Métodos Setters dos atributos
	public void setNome(String nome) {
		this.nome = nome;
	}

	public void setCpf(long cpf) {
		this.cpf = cpf;
	}

	public void setTelefone(int telefone) {
		this.telefone = telefone;
	}

}
