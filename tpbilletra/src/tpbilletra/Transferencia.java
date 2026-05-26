package tpbilletra;


public class Transferencia extends Actividad {

    private Cuenta origen;

    private Cuenta destino;

    public Transferencia(Cuenta origen,
                         Cuenta destino,
                         double monto) {

        super(monto);

        if (origen == null || destino == null) {
            throw new RuntimeException("Cuenta inválida");
        }

        if (origen == destino) {
            throw new RuntimeException("No puede transferirse a la misma cuenta");
        }

        this.origen = origen;
        this.destino = destino;

        origen.transferir(destino, monto);
    }

    @Override
    public String toString() {

        return "Transferencia de $" + monto +
               " desde " + origen +
               " hacia " + destino +
               " - " + fecha;
    }
}