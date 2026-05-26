package tpbilletra;

public class CuentaPremium extends Cuenta{
    
	private static final double SALDO_MINIMO = 500000;

	public CuentaPremium(String cvu, String alias, Usuario titular) {
		super(cvu, alias, titular);
	}

    @Override
    protected boolean puedeExtraer(double monto) {

        return (saldo - monto) >= SALDO_MINIMO;
    }

    @Override
    public String toString() {

        return "Premium: " + alias + " (" + cvu + ")";
    }
}

