package strategy;

public class PagamentoDinheiro implements PagamentoStrategy {

    @Override
    public double pagar(double valor) {
        return valor * 0.95; // 5% desconto
    }
}