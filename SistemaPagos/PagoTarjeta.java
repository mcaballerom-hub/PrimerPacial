package SistemaPagos;

public class PagoTarjeta extends Pago {
    private String numeroTarjeta;

    public PagoTarjeta(double monto, String numeroTarjeta) {
        super(monto);
        this.numeroTarjeta = numeroTarjeta;
    }

    @Override
    public void procesarPago() {
        System.out.println("Procesando pago con tarjeta terminada en " 
            + numeroTarjeta.substring(numeroTarjeta.length() - 4) 
            + " por un monto de $" + monto);
    }
}