import java.util.Scanner;

// Abstração Conta: Responsável por operações bancárias
// como sacar, depositar, transferir
public abstract class Conta implements IConta {
	Scanner scanner = new Scanner(System.in);

	private static final int AGENCIA_PADRAO = 101;
	private static int SEQUENCIAL = 1250;

	protected int agencia;
	protected int numero;
	protected double saldo;
	protected Cliente cliente;
	protected Banco banco;

	// Construtor de Conta ao registrar Cliente novo
	public Conta(String nome, long cpf, int telefone) {
		this.agencia = Conta.AGENCIA_PADRAO;
		this.numero = SEQUENCIAL;
		this.saldo = 0;
		this.banco = Banco.getInstance();
		this.cliente = new Cliente(nome, cpf, telefone);
		banco.adicionarConta(this);
		// this é uma autorreferência ao objeto atual que está sendo construído.
	}

	// Construtor de Conta com Cliente já existente
	public Conta(Cliente cliente) {
		this.agencia = Conta.AGENCIA_PADRAO;
		this.numero = SEQUENCIAL;
		this.saldo = 0;
		this.banco = Banco.getInstance();
		this.cliente = cliente;
		banco.adicionarConta(this);
		// this é uma autorreferência ao objeto atual que está sendo construído.
	}

	// Implementação dos métodos da Conta dispobibilizados na Interface

	// Implementação do método de saque
	@Override
	public void sacar(double valor) {
		// Testa se o valor sacado é zero ou negativo e retorna mensagem de erro
		if (valor <= 0) {
			System.out.println("ERRO: Valor deve ser maior que zero");
			// Testa se após o saque o saldo final será negativo e avisa ao cliente
		} else if (saldo == 0 || (saldo - valor) < 0) {
			System.out.printf(
					"Seu saldo é de R$%.2f, se você sacar R$%.2f, entrará no cheque-especial. ",
					saldo, valor);
			// Define variável de operação como verdadeira
			boolean continuarOperacao = true;
			// Inicia loop perguntando ao cliente se quer prosseguir com o saque
			do {
				System.out.println("Deseja continuar? Digite \"S\" para Sim, e \"N\" para Cancelar");
				// Lê a entrada do cliente
				String menu = scanner.nextLine();
				// A partir da entrada, escolhe a opção
				switch (menu.toUpperCase()) {
					// Caso cliente queira prosseguir
					case "S" -> {
						// Faz o saque e debita do saldo
						saldo -= valor;
						// Informa o valor final negativo do saldo
						System.out.println("Seu saldo está negativo: R$" + saldo);
						// Muda a variável de operação para falsa e encerra o loop
						continuarOperacao = false;
					}
					// Caso cliente queira prosseguir
					case "N" -> {
						// Informa que a operação foi cancelada
						System.out.println("Operação Cancelada");
						// Muda a variável de operação para falsa e encerra o loop
						continuarOperacao = false;
					}
					// Caso o usurário digite outra coisa
					// Informa que a opção é inválida e segue o loop
					default -> System.out.println("Opção Inválida");
				}
				// Repete o loop enquanto a variável de operação for verdadeira
			} while (continuarOperacao);
			// Caso o saldo não fique negativo após o saque
		} else {
			// Faz o saque e debita do saldo
			saldo -= valor;
			// Informa o saldo final
			System.out.println("Seu saldo após o saque é: R$" + saldo);
		}
	}

	// Implementação do método de depósito
	@Override
	public void depositar(double valor) {
		// Verifica se o valor depositado é negativo
		if (!(valor <= 0)) {
			// Informa mensagem de erro que o valor deve ser positivo
			System.out.println("ERRO: O valor depositado deve ser maior que zero");
			// Caso o valor seja positivo
		} else {
			// Acrescenta o valor ao saldo
			saldo += valor;
			// Informa o saldo atualizado
			System.out.println("Saldo final é de R$" + saldo);
		}
	}

	// Implementação do método de depósito
	@Override
	public void transferir(double valor, int numContaDestino) {
		// Cria objeto tipo Conta a partir do número de conta informado no argumento. A
		// função getConta retorna o objeto Conta da Coleção
		Conta contaDestino = banco.getConta(numContaDestino);
		// Testa se a Conta existe
		if (contaDestino != null) {
			// Se a existir, chama o método sacar para a conta informada na chamada do
			// método tranferir (this) passando o valor como argumento
			this.sacar(valor);
			// Segue chamando o método depósito para a conta de destindo passando o valor
			// como argumento
			contaDestino.depositar(valor);
			System.out.printf("A soma de R$ %.2f foi transferida para a conta %d, no nome de %s", valor,
					numContaDestino, contaDestino.getCliente().getNome());
		}
	}

	// Métodos getters para os atributos da Conta
	public int getAgencia() {
		return agencia;
	}

	public int getNumero() {
		return numero;
	}

	public double getSaldo() {
		return saldo;
	}

	public Cliente getCliente() {
		return cliente;
	}

	protected void imprimirInfosComuns() {
		System.out.println(String.format("Titular: %s", this.cliente.getNome()));
		System.out.println(String.format("Agencia: %d", this.agencia));
		System.out.println(String.format("Numero: %d", this.numero));
		System.out.println(String.format("Saldo: %.2f", this.saldo));
	}
}
