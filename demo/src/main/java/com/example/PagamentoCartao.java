package strategy;

public class PagamentoCartao implements PagamentoStrategy {

    @Override
    public double pagar(double valor) {
        return valor + (valor * 0.05); // taxa de 5%
    }
}