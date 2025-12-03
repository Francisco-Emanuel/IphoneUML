public class Iphone implements ReprodutorMusical, AparelhoTelefonico, NavegadorNaInternet {
    // Navegador Internet
    public void exibirPagina(String url) {
        System.out.println("Exibindo pagina: " + url);
    }

    public void adicionarNovaAba() {
        System.out.println("Nova aba adicionada");
    }

    public void atualizarPagina() {
        System.out.println("Pagina atualizada");
    }

    // Aparelho telefonico
    public void ligar(String numero) {
        System.out.println("Ligando para: " + numero);
    }

    public void atender() {
        System.out.println("Atendendo");
    }

    public void iniciarCorreioVoz() {
        System.out.println("Iniciando correio de voz");
    }

    // Reprodutor musical
    public void tocar() {
        System.out.println("Tocando musica");
    }

    public void pausar() {
        System.out.println("Pausando musica");
    }

    public void selecionarMusica(String musica) {
        System.out.println("Musica selecionada: " + musica);
    }

}
