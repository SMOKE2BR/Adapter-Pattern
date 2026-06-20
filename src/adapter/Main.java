package adapter;

public class Main {
    static void main(String[] args) {
        IPagamento pagamentoReais = new PagamentoReais();
        pagamentoReais.pagar(100);
        System.out.println("Valor pago em reais: R$" + pagamentoReais.getValorPago());

        IPagamento pagamentoDolares = new PagamentoDolaresAdapter();
        pagamentoDolares.pagar(100);
        System.out.println("Valor pago convertido em reais: R$" + pagamentoDolares.getValorPago());
    }
}
