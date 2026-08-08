package SistemaPagos;

public class PagoEfectivo extends Pago {
    private double montoRecibido;

    public PagoEfectivo(double monto, double montoRecibido) {
        super(monto);
        this.montoRecibido = montoRecibido;
    }

    @Override
    public void procesarPago() {
        double cambio = montoRecibido - monto;
        System.out.println("Procesando pago en efectivo por $" + monto 
            + " | Recibido: $" + montoRecibido 
            + " | Cambio: $" + cambio);
    }
}