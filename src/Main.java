import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Banco banco = Banco.getInstance();

		System.out.println("Bem-vindo ao " + banco.getNome() + ". Escolha uma opção abaixo:");
		System.out.println("1 - Já sou cliente");
		System.out.println("2 - Não sou cliente");
		int menu = scanner.nextInt();

		while (true) {
			switch (menu) {
				case 1 -> {
					System.out.println("Digite o seu CPF:");
					long codeCpf = scanner.nextLong();
					Cliente cliente = banco.getClienteCpf(codeCpf);
					System.out.println("Olá " + banco.getClienteCpf(codeCpf).getNome());
				}
				case 2 -> {
				}
			}
			Cliente venilton = new Cliente("Venilton", 12345678925, 99874562);

			Conta cc = new ContaCorrente(venilton);
			Conta poupanca = new ContaPoupanca(venilton);

			cc.depositar(100);
			cc.transferir(100, poupanca);

			cc.imprimirExtrato();
			poupanca.imprimirExtrato();
		}

	}
}
