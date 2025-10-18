public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Alvino Pedrosa Ferreira", "065.989.144.19");

        ContaCorrente cc = new ContaCorrente("0001", "12345-6", 3500.0);
        ContaPoupanca cp = new ContaPoupanca("0001", "54321-0", 12000.0);

        cliente.adicionarConta(cc);
        cliente.adicionarConta(cp);

        System.out.println(" ");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println(" ");
        System.out.println("- Saldos Iniciais -");
        System.out.printf("Conta Corrente: R$ %.2f%n", cc.getSaldo());
        System.out.printf("Poupança: R$ %.2f%n%n", cp.getSaldo());

        System.out.println("- Operações -");

        cc.depositar(200.0);
        System.out.printf("Saldo CC após depósito (R$200,00): R$ %.2f%n", cc.getSaldo());

        cc.sacar(100.0);
        System.out.printf("Saldo CC após saque (R$100,00, com taxa de R$0,50): R$ %.2f%n", cc.getSaldo());

        cp.sacar(150.0);
        System.out.printf("Saldo Poupança após saque (R$150,00, sem taxa): R$ %.2f%n", cp.getSaldo());

        System.out.println();
        cc.transferir(300.00, cp);
        System.out.println();

        System.out.println("- Saldos Finais -");
        System.out.printf("Conta Corrente: R$ %.2f%n", cc.getSaldo());
        System.out.printf("Poupança: R$ %.2f%n%n", cp.getSaldo());

        CalculadorDeImpostos calculador = new CalculadorDeImpostos();
        calculador.exibeValor(cc);
    }
}