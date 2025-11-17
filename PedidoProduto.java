public class PedidoProduto extends Pedido {
  private double valor;
  private double frete;
  private String bairro;

  public PedidoProduto(double valor, double frete, String bairro) {
    this.frete = frete;
    this.valor = valor;
    this.bairro = bairro;
  }

  @Override
  public void validar() {
    System.out.println("Pedido de Produto Físico Validado\n");
  }

  @Override
  public double calcularValor() {
    return valor + frete;
  }

  @Override
  public void notificar() {
    System.out.println("Parabéns pela compra de produto físico\n");
  }

  @Override
  public void entregar() {
    System.out.println("Pedido sendo entregue para: " + bairro);
  }

}
