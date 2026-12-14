package m08_heranca;

// Classe pai: reúne os atributos e comportamentos comuns.
public class Notificacao {
    private String destinatario;
    private String mensagem;

    public Notificacao(String destinatario, String mensagem) {
        this.destinatario = destinatario;
        this.mensagem = mensagem;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void enviar() {
        System.out.println("Enviando notificação para " + destinatario);
    }

    public void exibirResumo() {
        System.out.println("Destinatário: " + destinatario);
        System.out.println("Mensagem: " + mensagem);
    }
}
