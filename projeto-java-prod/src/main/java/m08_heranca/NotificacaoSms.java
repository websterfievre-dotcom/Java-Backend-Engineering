package m08_heranca;

public class NotificacaoSms extends Notificacao {
    private String remetente;

    public NotificacaoSms(String destinatario, String mensagem, String remetente) {
        super(destinatario, mensagem);
        this.remetente = remetente;
    }

    public String getRemetente() {
        return remetente;
    }

    public void setRemetente(String remetente) {
        this.remetente = remetente;
    }

    @Override
    public void enviar() {
        System.out.println("Simulando envio de SMS para " + getDestinatario());
        System.out.println("Remetente: " + remetente);
        System.out.println("Mensagem: " + getMensagem());
    }
}
