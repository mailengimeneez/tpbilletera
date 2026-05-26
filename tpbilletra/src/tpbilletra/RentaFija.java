package tpbilletra;

public class RentaFija extends Inversion {

    private double tasaInteres;

    public RentaFija(Cuenta cuentaOrigen, double monto,int plazo, double tasaInteres) {

        super(cuentaOrigen, monto, plazo);

        if (tasaInteres <= 0) {
            throw new RuntimeException("Tasa inválida");
        }

        this.tasaInteres = tasaInteres;
    }

    public double calcularRendimiento() {

        return monto + (monto * tasaInteres / 100);
    }

    @Override
    public String toString() {

        return "Renta Fija: $" + monto +
               " a " + plazo +
               " días - tasa " + tasaInteres + "%";
    }
}