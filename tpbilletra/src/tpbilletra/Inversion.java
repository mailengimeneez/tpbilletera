package tpbilletra;

public abstract class Inversion extends Actividad {

    protected Cuenta cuentaOrigen;

    protected int plazo;

    public Inversion(Cuenta cuentaOrigen,
                     double monto,
                     int plazo) {

        super(monto);

        if (cuentaOrigen == null) {
            throw new RuntimeException("Cuenta inválida");
        }

        if (plazo <= 0) {
            throw new RuntimeException("Plazo inválido");
        }

        this.cuentaOrigen = cuentaOrigen;
        this.plazo = plazo;

        cuentaOrigen.extraer(monto);
    }

    @Override
    public abstract String toString();
}
