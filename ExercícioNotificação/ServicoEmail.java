public class ServicoEmail extends ServicoNotificacao {

    @Override
    public Notificacao criarNotificacao() {
        return new Email();
    }
}