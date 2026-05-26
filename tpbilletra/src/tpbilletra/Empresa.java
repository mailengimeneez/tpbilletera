package tpbilletra;

public class Empresa {

    private String cuit;

    private String nombreFantasia;

    public Empresa(String cuit,
                   String nombreFantasia,
                   String telefono,
                   String email,
                   String nombreContacto) {

        this.cuit = cuit;
        this.nombreFantasia = nombreFantasia;
    }

    public boolean sosLaEmpresa(String cuit) {

        return this.cuit.equals(cuit);
    }
}