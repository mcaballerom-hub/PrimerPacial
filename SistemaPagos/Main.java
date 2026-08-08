package SistemaPagos;

public class Main {
    public static void main(String[] args) {
        Pago pago1 = new PagoTarjeta(150.00, "4532123456789012");
        Pago pago2 = new PagoEfectivo(80.00, 100.00);

        // Polimorfismo: arreglo de tipo Pago con objetos distintos
        Pago[] pagos = { pago1, pago2 };

        for (Pago p : pagos) {
            p.procesarPago(); // cada uno ejecuta su propia versión
            System.out.println("-------------------");
        }
    }
}