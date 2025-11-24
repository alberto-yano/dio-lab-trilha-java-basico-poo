package br.com.dio.desafio;

public class NavegadorInternetImpl implements NavegadorInternet {

  @Override
  public void exibirPagina( String url ) {
    System.out.println( "Exibindo a página da web: " + url );
  }

  @Override
  public void adicionarNovaAba( String url ) {
    System.out.println( "Adicionando uma nova aba com a página da web: " + url );
  }

  @Override
  public void atualizarPagina() {
    System.out.println( "Atualizando a página da web atual." );
  }

}
