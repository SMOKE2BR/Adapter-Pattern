package adapter;

public class PagamentoDolaresAdapter implements IPagamento {
    private static final double COTACAO_DOLAR = 5.0;
    private PagamentoDolares pagamentoDolares;

    public PagamentoDolaresAdapter() {
        this.pagamentoDolares = new PagamentoDolares();
    }

    @Override
    public void pagar(double valor) {
        double valorEmDolares = valor / COTACAO_DOLAR;
        pagamentoDolares.pagarEmDolares(valorEmDolares);
    }

    @Override
    public double getValorPago() {
        return pagamentoDolares.getValorEmDolares() * COTACAO_DOLAR;
    }
}
