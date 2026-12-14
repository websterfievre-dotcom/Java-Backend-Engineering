package m08_heranca;

// Classe filha: reutiliza os atributos da classe pai.
public class NotificacaoEmail extends Notificacao {
    private String assunto;

    public NotificacaoEmail(String destinatario, String mensagem, String assunto) {
        super(destinatario, mensagem);
        this.assunto = assunto;
    }

    public String getAssunto() {
        return assunto;
    }

    public void setAssunto(String assunto) {
        this.assunto = assunto;
    }

    // Sobrescreve o comportamento herdado.
    @Override
    public void enviar() {
        System.out.println("Simulando envio de e-mail para " + getDestinatario());
        System.out.println("Assunto: " + assunto);
        System.out.println("Mensagem: " + getMensagem());
    }
}
