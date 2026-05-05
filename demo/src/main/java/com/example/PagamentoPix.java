package strategy;

public class PagamentoPix implements PagamentoStrategy {

    @Override
    public double pagar(double valor) {
        return valor * 0.90; // 10% desconto
    }
}