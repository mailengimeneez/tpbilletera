package tpbilletra;


public class CuentaRegular extends Cuenta {

    private static final double LIMITE = 5000000;

    public CuentaRegular(String cvu, String alias, Usuario titular) {

        super(cvu, alias, titular);
    }

    @Override
    public void depositar(double monto) {

        if (saldo + monto > LIMITE) {
            throw new RuntimeException("Límite excedido");
        }

        super.depositar(monto);
    }

    @Override
    public String toString() {

        return "Regular: " + alias + " (" + cvu + ")";
    }
}

