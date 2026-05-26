package tpbilletra;

import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private String dni;
    private String nombre;
    private String telefono;
    private String email;

    private List<Cuenta> cuentas;

    public Usuario(String dni, String nombre, String telefono, String email) {

        if (dni == null || dni.isEmpty()) {
            throw new RuntimeException("DNI inválido");
        }

        if (nombre == null || nombre.isEmpty()) {
            throw new RuntimeException("Nombre inválido");
        }

        this.dni = dni;
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;

        cuentas = new ArrayList<>();
    }

    public void agregarCuenta(Cuenta cuenta) {
        cuentas.add(cuenta);
    }

    public boolean sosElUsuario(String dni) {
        return this.dni.equals(dni);
    }

    public List<String> consultarCuentas() {

        List<String> lista = new ArrayList<>();

        for (Cuenta cuenta : cuentas) {
            lista.add(cuenta.toString());
        }

        return lista;
    }

    public Cuenta buscarCuenta(String cvu) {

        for (Cuenta cuenta : cuentas) {

            if (cuenta.sosLaCuenta(cvu)) {
                return cuenta;
            }
        }

        return null;
    }

    @Override
    public String toString() {
        return nombre + " - " + dni;
    }
}