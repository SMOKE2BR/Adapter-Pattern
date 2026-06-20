package adapter;

public interface IPagamento {
    void pagar(double valor);
    double getValorPago();
}
