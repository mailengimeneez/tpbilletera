package tpbilletra;

public class FondoLiquidez extends Inversion {

    private boolean precancelable;

    public FondoLiquidez(Cuenta cuentaOrigen,
                         double monto,
                         int plazo) {

        super(cuentaOrigen, monto, plazo);

        if (monto < 20000000) {
            throw new RuntimeException("Monto insuficiente");
        }

        if (!(cuentaOrigen instanceof CuentaCorporativa)) {
            throw new RuntimeException("Solo para cuentas corporativas");
        }

        precancelable = false;
    }

    public boolean esPrecancelable() {

        return precancelable;
    }

    @Override
    public String toString() {

        return "Fondo de Liquidez: $" + monto +
               " a " + plazo +
               " días";
    }
}
