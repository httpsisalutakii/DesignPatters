public class ServicoPush extends ServicoNotificacao {

    @Override
    public Notificacao criarNotificacao() {
        return new Push();
    }
}