public class CalculadorDeImpostos {

    public void exibeValor(Tributavel t) {
        System.out.println("- Cálculo de Imposto -");
        double valorImposto = t.getValorImposto();
        System.out.printf("Valor a ser pago: R$ %.2f%n", valorImposto);
    }
}