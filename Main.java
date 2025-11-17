public class Main {
  public static void main() {
    Pedido produto = new PedidoProduto(210, 12, "Vinhais");
    produto.processaPedido();

    Pedido produto3 = new PedidoAssinatura(210, true, 24);
    produto3.processaPedido();

    Pedido produto2 = new PedidoAssinatura(210, false, 24);
    produto2.processaPedido();

  }

}
