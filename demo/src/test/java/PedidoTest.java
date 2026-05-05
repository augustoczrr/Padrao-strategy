package strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    @Test
    void deveCalcularPagamentoComCartao() {
        Pedido pedido = new Pedido(100.0);
        pedido.setEstrategia(new PagamentoCartao());

        assertEquals(105.0, pedido.calcularPagamento());
    }

    @Test
    void deveCalcularPagamentoComPix() {
        Pedido pedido = new Pedido(100.0);
        pedido.setEstrategia(new PagamentoPix());

        assertEquals(90.0, pedido.calcularPagamento());
    }

    @Test
    void deveCalcularPagamentoComDinheiro() {
        Pedido pedido = new Pedido(100.0);
        pedido.setEstrategia(new PagamentoDinheiro());

        assertEquals(95.0, pedido.calcularPagamento());
    }
}