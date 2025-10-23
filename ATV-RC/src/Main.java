public class Main {
    public static void main(String[] args) {
        PedidoService pedidoService = new PedidoService();

        String tipoCliente = "VIP";
        double valorPedido = 500.0;

        pedidoService.processarPedido(tipoCliente, valorPedido);


    }
}
