package m08_heranca;

/*
 * Exemplo profissional: notificações de pedidos de um e-commerce.
 * Ordem de estudo: Notificacao, NotificacaoEmail, NotificacaoSms, MainNotificacao.
 * Conceitos: encapsulamento, construtores, extends, super, getters, setters e @Override.
 * Apenas simulação no console, sem envio real.
 */
public class MainNotificacao {
    public static void main(String[] args) {
        NotificacaoEmail email = new NotificacaoEmail(
                "cliente@example.com", "Seu pedido foi confirmado.", "Pedido 1001");
        email.enviar(); // Método sobrescrito na classe filha.
        email.exibirResumo(); // Método herdado da classe pai.

        System.out.println("--------------------------------");

        NotificacaoSms sms = new NotificacaoSms(
                "555-0100", "Seu pedido saiu para entrega.", "Loja Online");
        sms.enviar();
        sms.exibirResumo();
    }
}
