

public class App {
    public static void main(String args[]) {
        Iphone iphone = new Iphone();

        iphone.tocar();
        iphone.pausar();
        iphone.selecionarMusica("Crawling - Linkin Park");

        iphone.ligar("4002-8922");
        iphone.atender();
        iphone.iniciarCorreioVoz();

        iphone.exibirPagina("youtube.com");
        iphone.adicionarNovaAba();
        iphone.atualizarPagina();
    }
}
