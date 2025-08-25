
public class ContaCorrente extends Conta {

	public ContaCorrente(String nome, long cpf, int telefone) {
		super(nome, cpf, telefone);
		this.numero += 1;
	}

	public ContaCorrente(Cliente cliente) {
		super(cliente);
		this.numero += 1;
	}

	@Override
	public void imprimirExtrato() {
		System.out.println("=== Extrato Conta Corrente ===");
		super.imprimirInfosComuns();
	}

}
