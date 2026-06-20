package adapter;

public class PagamentoReais implements IPagamento {
    private double valorPago;

    @Override
    public void pagar(double valor) {
        this.valorPago = valor;
        System.out.println("Pagamento realizado em reais: R$" + valor);
    }

    @Override
    public double getValorPago() {
        return valorPago;
    }
}
