public class PedidoAssinatura extends Pedido {
  private double mensalidade;
  private boolean anual;
  private double download;

  public PedidoAssinatura(double mensalidade, boolean anual, double download) {
    this.mensalidade = mensalidade;
    this.anual = anual;
    this.download = download;
  }

  @Override
  public void validar() {
    System.out.println("Pedido de Assinatura Validado\n");
  }

  @Override
  public double calcularValor() {
    if (anual) {
      return mensalidade * 11;
    } else {
      return mensalidade;
    }
  }

  @Override
  public void notificar() {
    System.out.println("Parabéns pela compra da Assinatura\n");
  }

  @Override
  public void entregar() {
    System.out.println("Tamanho do download" + download + "... arquivo enviado por e-mail\n");
  }

}
