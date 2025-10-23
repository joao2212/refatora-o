public class PedidoService {

    private final DescontoService descontoService = new DescontoService();
    private final EmailService emailService = new EmailService();

    public void processarPedido(String tipoCliente, double valorPedido) {
        double desconto = descontoService.calcularDesconto(tipoCliente, valorPedido);
        double total = valorPedido - desconto;

        System.out.println("Total com desconto: " + total );
        emailService.enviarConfirmacao(total);
    }
}
