
public class ContaPoupanca extends Conta {

	public ContaPoupanca(String nome, long cpf, int telefone) {
		super(nome, cpf, telefone);
		this.numero += 2;
	}

	public ContaPoupanca(Cliente cliente) {
		super(cliente);
		this.numero += 2;
	}

	@Override
	public void imprimirExtrato() {
		System.out.println("=== Extrato Conta Poupan�a ===");
		super.imprimirInfosComuns();
	}
}
