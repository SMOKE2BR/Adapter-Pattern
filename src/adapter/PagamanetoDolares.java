package adapter;

public class PagamentoDolares {
    private double valorEmDolares;

    public void pagarEmDolares(double d) {
        this.valorEmDolares = d;
        System.out.println("Pagamento realizado em dólares: $" + d);
    }

    public double getValorEmDolares() {
        return valorEmDolares;
    }
}
