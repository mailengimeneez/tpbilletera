package tpbilletra;

public abstract class Cuenta {

    protected String cvu;
    protected String alias;

    protected double saldo;

    protected Usuario titular;

    public Cuenta(String cvu, String alias, Usuario titular) {

        if (cvu == null || cvu.isEmpty()) {
            throw new RuntimeException("CVU inválido");
        }

        if (alias == null || alias.isEmpty()) {
            throw new RuntimeException("Alias inválido");
        }

        this.cvu = cvu;
        this.alias = alias;
        this.titular = titular;

        saldo = 0;
    }

    public void depositar(double monto) {

        if (monto <= 0) {
            throw new RuntimeException("Monto inválido");
        }

        saldo += monto;
    }

    public void extraer(double monto) {

        if (!puedeExtraer(monto)) {
            throw new RuntimeException("Saldo insuficiente");
        }

        saldo -= monto;
    }

    public void transferir(Cuenta destino, double monto) {

        extraer(monto);

        destino.depositar(monto);
    }

    protected boolean puedeExtraer(double monto) {
        return saldo >= monto;
    }

    public boolean sosLaCuenta(String cvu) {
        return this.cvu.equals(cvu);
    }

    public double consultarSaldo() {
        return saldo;
    }
    public String obtenerCvu() {
        return cvu;
    }

    @Override
    public String toString() {

        return alias + " (" + cvu + ")";
    }
}