public class DescontoService {

    public double calcularDesconto(String tipoCliente, double valor) {
        if (tipoCliente.equals("VIP")) {
            return valor * 0.10;
        } else if (tipoCliente.equals("NOVO") && valor < 1000) {
            return valor * 0.05;
        }
        return 0;
    }
}
