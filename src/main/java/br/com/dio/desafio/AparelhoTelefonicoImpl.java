package br.com.dio.desafio;

public class AparelhoTelefonicoImpl implements  AparelhoTelefonico {

  @Override
  public void ligar( String numero ) {
    System.out.println("Ligando para " + numero );
  }

  @Override
  public void atender() {
    System.out.println("Atendendo a ligação" );
  }

  @Override
  public void iniciarCorreioVoz() {
    System.out.println("Iniciando correio de voz" );
  }

}
