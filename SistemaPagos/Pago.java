package SistemaPagos;

public abstract class Pago {
    protected double monto;

    public Pago(double monto) {
        this.monto = monto;
    }

    // Método abstracto: cada tipo de pago procesa distinto
    public abstract void procesarPago();
}