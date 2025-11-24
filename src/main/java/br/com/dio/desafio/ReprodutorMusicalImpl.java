package br.com.dio.desafio;

public class ReprodutorMusicalImpl implements ReprodutorMusical {

  @Override
  public void tocar() {
    System.out.println( "Tocando Musica." );
  }

  @Override
  public void pausar() {
    System.out.println("Musica Pausada.");
  }

  @Override
  public void selecionarMusica( String musica ) {
    System.out.println( "Musica selecionada: " + musica );
  }

}
