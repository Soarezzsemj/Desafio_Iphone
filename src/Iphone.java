public class Iphone implements ReprodutorMusical, AparelhoTelefone,NavegadorInternet {

    private String url;


    public void adicionarNovaAba() {
        System.out.println("nova aba adicionada");
    }


    public void atualizarPagina() {
        System.out.println("aba atualizada");
    }


    public void exibirPagina(String url) {
        System.out.println("URL DA SUA PAGINA : " + url);
    }

    private String numero;

    public void ligar(String numero) {
        System.out.println("Numero discado = " + numero);
    }

    public void atender() {
        System.out.println("Ligação sendo atendida");
    }

    public void iniciarCorreioVoz() {
        System.out.println("Correio de voz iniciado");
    }

    private String musicaAtual;

    public void tocar() {
        System.out.println("Tocando " + musicaAtual);
    }


    public void pausar() {
        System.out.println("Musica pausada");
    }

    public void selecionarMusica(String musica) {
        this.musicaAtual = musica;
        System.out.println("Musica selecionada: " + musica);
    }



    public static void main(String[] args) {


        System.out.println("MUSICA");
        ReprodutorMusical reprodutor = new Iphone();
        reprodutor.selecionarMusica("House Caio");
        reprodutor.tocar();
        reprodutor.pausar();


        System.out.println("TELEFONE");
        AparelhoTelefone aparelho = new Iphone();
        aparelho.ligar("4002-8922");
        aparelho.atender();
        aparelho.iniciarCorreioVoz();


        System.out.println("NAVEGADOR");
        NavegadorInternet nav = new Iphone();
        nav.adicionarNovaAba();
        nav.atualizarPagina();
        nav.exibirPagina("www.youtube.com");

    }
}
