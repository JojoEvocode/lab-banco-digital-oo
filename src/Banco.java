import java.util.HashMap;

import java.util.Map;

// Abstração Banco: Responsável por gerenciar
// o relacionamento entre contas e clientes
// A Classe Banco usa um Padrão Singleton, garantindo que só exista uma instância do Banco em toda aplicação
public class Banco {

	// Define o nome do Banco
	public final String nome = "Banco DIO";
	// Cria a única instância no carregamento da classe
	// static → Pertence à classe, não a objetos individuais
	// final → Não pode ser reatribuída
	private static final Banco INSTANCE = new Banco();

	// construtor privato para evitar instâncias externas
	// Outras classes não podem criar instâncias com new Banco()
	private Banco() {
	}

	// Método estático (pode ser chamado sem instância) para acessar única instância
	// da Classe
	public static Banco getInstance() {
		return INSTANCE;
	}

	// Método Getter para nome do Banco
	public String getNome() {
		return nome;
	}

	// Cria coleção com as Contas dos Clientes. Chave é número da conta, e valor é o
	// objeto Conta (agência, número, saldo, cliente com nome, CPF, telefone)
	private Map<Integer, Conta> contasClientes = new HashMap<>();
	// Cria coleção com os Dados dos Clientes. Chave é o CPF e o valor o objeto
	// Cliente (nome, CPF, telefone).
	private Map<Long, Cliente> clientesDados = new HashMap<>();

	// Método de atualizar Coleção de Contas e Clientes após CRIAÇÃO de conta e
	// clientes novos
	public void adicionarContaCliente(Conta conta) {
		// Adiciona à coleção a "conta" passada no argumento,
		// colocando o número dela "conta.getNumero()" como chave e ela própria "conta"
		// como valor.
		contasClientes.put(conta.getNumero(), conta);
		// Adiciona à coleção o Cliente passado no argumento, colocando
		// o cpf como chave "conta.getCliente().getCpf()" e o objeto de tipo CLiente
		// "conta.getCliente()" como valor.
		clientesDados.put(conta.getCliente().getCpf(), conta.getCliente());
	}

	// Método de atualizar Coleção de Contas e Clientes após CRIAÇÃO de conta para
	// cliente antigos
	public void adicionarConta(Conta conta) {
		// Adiciona à coleção a "conta" passada no argumento,
		// colocando o número dela "conta.getNumero()" como chave e ela própria "conta"
		// como valor.
		contasClientes.put(conta.getNumero(), conta);
		// Como esse método é chamado apenas em casos de clientes que já tem cadastro,
		// não precisa atualizar a coleção de clientes
	}

	// Método de atualizar Coleção de Contas após REMOÇÃO de Conta (cliente
	// permanece)
	public void removerConta(int numeroConta) {
		if (contasClientes.containsKey(numeroConta)) {
			Conta contaRemovida = contasClientes.get(numeroConta);
			contasClientes.remove(numeroConta);
			clientesDados.remove(contaRemovida.getCliente().getCpf());
		}
	}

	// Método de atualizar Coleção de Contas após REMOÇÃO de Cliente (contas são
	// todas removidas)
	public void removerContaECliente(int numeroConta) {
		// Objeto contaRemovida é instanciado
		Conta contaRemovida = contasClientes.remove(numeroConta);
		if (contaRemovida != null) {
			clientesDados.remove(contaRemovida.getCliente().getCpf());
		}
	}

	// Getter para buscar conta na Coleção
	public Conta getConta(int numeroConta) {
		// Argumento do método pede o número de conta que é a chave da coleção, com esse
		// dado, o valor é retonado. ou seja um objeto do tipo Conta
		return contasClientes.get(numeroConta);
	}

	// Getter para buscar cliente na Coleção pelo CPF
	public Cliente getClienteCpf(long cpf) {
		// Argumento do método pede o número de CPF que é a chave da coleção, com esse
		// dado, o valor é retonado. ou seja um objeto do tipo Cliente
		return clientesDados.get(cpf);
	}
}
