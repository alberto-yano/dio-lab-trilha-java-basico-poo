<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&height=250&color=0:030737,60:2426aa&text=DIO%20Lab%20Trilha%20Java%20B%C3%A1sico-nl-POO&reversal=false&section=header&textBg=false&animation=fadeIn&fontColor=f8fafc&fontSize=50">

## Autor

- [Alberto Yano](https://github.com/alberto-yano)

## :question: Sobre

Esse projeto é um exercício da aula da **DIO "Trilha Java Básico"** onde o enunciado do projeto se encontra
neste [link](https://github.com/digitalinnovationone/trilha-java-basico/tree/main/desafios/poo).

## POO - Desafio

### Modelagem e Diagramação de um Componente iPhone

Neste desafio, você será responsável por modelar e diagramar a representação UML do componente iPhone, abrangendo suas funcionalidades como Reprodutor Musical, Aparelho Telefônico e Navegador na Internet.

#### Contexto
Com base no vídeo de lançamento do iPhone de 2007 (link abaixo), você deve elaborar a diagramação das classes e interfaces utilizando uma ferramenta UML de sua preferência. Em seguida, implemente as classes e interfaces no formato de arquivos `.java`.

[Lançamento iPhone 2007](https://www.youtube.com/watch?v=9ou608QQRq8)
- Minutos relevantes: 00:15 até 00:55

#### Funcionalidades a Modelar
1. **Reprodutor Musical**
    - Métodos: `tocar()`, `pausar()`, `selecionarMusica(String musica)`
2. **Aparelho Telefônico**
    - Métodos: `ligar(String numero)`, `atender()`, `iniciarCorreioVoz()`
3. **Navegador na Internet**
    - Métodos: `exibirPagina(String url)`, `adicionarNovaAba()`, `atualizarPagina()`

### Objetivo
1. Criar um diagrama UML que represente as funcionalidades descritas acima.
2. Implementar as classes e interfaces correspondentes em Java.

### Diagrama UML (Mermaid)
```mermaid
classDiagram
  class iPhone
  class ReprodutorMusical
  class AparelhoTelefonico
  class NavegadorInternet

  class ReprodutorMusicalImpl
  class AparelhoTelefonicoImpl
  class NavegadorInternetImpl
  
  <<interface>> ReprodutorMusical
  <<interface>> AparelhoTelefonico
  <<interface>> NavegadorInternet

  iPhone --> ReprodutorMusical
  iPhone --> AparelhoTelefonico
  iPhone --> NavegadorInternet

  ReprodutorMusicalImpl ..|> ReprodutorMusical
  AparelhoTelefonicoImpl ..|> AparelhoTelefonico
  NavegadorInternetImpl ..|> NavegadorInternet

  ReprodutorMusical : tocar()
  ReprodutorMusical : pausar()
  ReprodutorMusical : selecionarMusica( String musica )

  AparelhoTelefonico : ligar( String numero )
  AparelhoTelefonico : atender()
  AparelhoTelefonico : iniciarCorreioVoz()

  NavegadorInternet : exibirPagina( String url )
  NavegadorInternet : adicionarNovaAba()
  NavegadorInternet : atualizarPagina()

  ReprodutorMusicalImpl : tocar()
  ReprodutorMusicalImpl : pausar()
  ReprodutorMusicalImpl : selecionarMusica( String musica )

  AparelhoTelefonicoImpl : ligar( String numero )
  AparelhoTelefonicoImpl : atender()
  AparelhoTelefonicoImpl : iniciarCorreioVoz()

  NavegadorInternetImpl : exibirPagina( String url )
  NavegadorInternetImpl : adicionarNovaAba()
  NavegadorInternetImpl : atualizarPagina()
```