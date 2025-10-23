public class EmailService {

    public void enviarConfirmacao(double total) {
        if (total > 1000) {
            System.out.println("Enviando e-mail: Pedido de alto valor!" + "VIP");
        } else if (total < 1000) {
            System.out.println("Enviando e-mail: Pedido processado com sucesso!" + "NOVO");
        }
    }
}
