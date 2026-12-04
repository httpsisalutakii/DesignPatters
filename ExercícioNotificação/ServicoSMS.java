public class ServicoSMS extends ServicoNotificacao {

    @Override
    public Notificacao criarNotificacao() {
        return new SMS();
    }
}