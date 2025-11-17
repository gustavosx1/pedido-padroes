abstract class Pedido {

  public void processaPedido() {

    double valor = calcularValor();
    cobrar(valor);
    validar();
    entregar();
    notificar();
    pedidoConcluido();
  }

  protected abstract double calcularValor();

  protected abstract void validar();

  protected abstract void entregar();

  protected abstract void notificar();

  public void cobrar(double valor) {
    System.out.println("\nValor total da compra: " + valor + "\n");
  }

  public void pedidoConcluido() {
    System.out.println("PEDIDO CONCLUIDO COM SUCESSO\n\n------------------------------------------------------------");
  }

}
