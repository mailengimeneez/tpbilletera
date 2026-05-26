package tpbilletra;


public class VinculadaDivisa extends Inversion {

    private String divisaReferencia;

    private double tasaSobreDivisa;

    public VinculadaDivisa(Cuenta cuentaOrigen,
                           double monto,
                           int plazo,
                           String divisaReferencia,
                           double tasaSobreDivisa) {

        super(cuentaOrigen, monto, plazo);

        if (divisaReferencia == null || divisaReferencia.isEmpty()) {
            throw new RuntimeException("Divisa inválida");
        }

        if (tasaSobreDivisa <= 0) {
            throw new RuntimeException("Tasa inválida");
        }

        this.divisaReferencia = divisaReferencia;
        this.tasaSobreDivisa = tasaSobreDivisa;
    }

    public double calcularRendimiento() {

        return monto + (monto * tasaSobreDivisa / 100);
    }

    @Override
    public String toString() {

        return "Inversión en " + divisaReferencia +
               " por $" + monto +
               " a " + plazo +
               " días";
    }
}
