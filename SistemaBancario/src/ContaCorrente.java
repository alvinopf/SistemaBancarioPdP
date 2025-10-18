public class ContaCorrente extends Conta implements Tributavel {

    public ContaCorrente(String agencia, String numero, double saldo) {
        super(agencia, numero, saldo);
    }

    @Override
    public boolean sacar(double valor) {
        double valorComTaxa = valor + 0.50;
        if (this.saldo >= valorComTaxa && valor > 0) {
            this.saldo -= valorComTaxa;
            return true;
        }
        System.out.println("Saldo insuficiente ou valor inválido.");
        return false;
    }

    @Override
    public double getValorImposto() {
        return this.saldo * 0.01;
    }
}