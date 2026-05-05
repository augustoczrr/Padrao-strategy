package strategy;

public class Pedido {

    private double valor;
    private PagamentoStrategy estrategia;

    public Pedido(double valor) {
        this.valor = valor;
    }

    public void setEstrategia(PagamentoStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public double calcularPagamento() {
        return estrategia.pagar(valor);
    }
}