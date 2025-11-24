package br.com.dio.desafio;

public class IPhone {

  static void main() {
    NavegadorInternet navegador = new NavegadorInternetImpl();
    navegador.exibirPagina( "www.google.com" );
    navegador.adicionarNovaAba( "www.youtube.com" );
    navegador.atualizarPagina();

    ReprodutorMusical reprodutorMusical = new ReprodutorMusicalImpl();
    reprodutorMusical.selecionarMusica( "Imagine - John Lennon" );
    reprodutorMusical.tocar();
    reprodutorMusical.pausar();

    AparelhoTelefonico aparelhoTelefonico = new AparelhoTelefonicoImpl();
    aparelhoTelefonico.ligar( "1234-5678" );
    aparelhoTelefonico.atender();
    aparelhoTelefonico.iniciarCorreioVoz();
  }

}
