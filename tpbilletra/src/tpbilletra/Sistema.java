package tpbilletra;

import java.util.ArrayList;
import java.util.List;

public  class Sistema implements IBilletera {

    private List<Usuario> usuarios;

    private List<Empresa> empresas;

    private List<Actividad> historial;

    public Sistema() {

        usuarios = new ArrayList<>();

        empresas = new ArrayList<>();

        historial = new ArrayList<>();
    }

    @Override
    public void registrarUsuario(String dni,
                                 String nombre,
                                 String telefono,
                                 String email) {

        if (buscarUsuario(dni) != null) {
            throw new RuntimeException("Usuario ya registrado");
        }

        Usuario usuario =
                new Usuario(dni,
                            nombre,
                            telefono,
                            email);

        usuarios.add(usuario);
    }

    @Override
    public String crearCuentaRegular(String dniUsuario,
                                     String alias) {

        Usuario usuario = buscarUsuario(dniUsuario);

        if (usuario == null) {
            throw new RuntimeException("Usuario inexistente");
        }

        Cuenta cuenta =
                new CuentaRegular(generarCvu(),
                                  alias,
                                  usuario);

        usuario.agregarCuenta(cuenta);

        return cuenta.obtenerCvu();
    }

    @Override
    public String crearCuentaPremium(String dniUsuario,
                                     String alias,
                                     double depositoInicial) {

        Usuario usuario = buscarUsuario(dniUsuario);

        if (usuario == null) {
            throw new RuntimeException("Usuario inexistente");
        }

        CuentaPremium cuenta =
                new CuentaPremium(generarCvu(),
                                  alias,
                                  usuario);

        cuenta.depositar(depositoInicial);

        usuario.agregarCuenta(cuenta);

        return cuenta.obtenerCvu();
    }

    @Override
    public String crearCuentaCorporativa(String dniUsuario,
                                         String alias,
                                         String cuitEmpresa) {

        Usuario usuario = buscarUsuario(dniUsuario);

        Empresa empresa = buscarEmpresa(cuitEmpresa);

        if (usuario == null) {
            throw new RuntimeException("Usuario inexistente");
        }

        if (empresa == null) {
            throw new RuntimeException("Empresa inexistente");
        }

        Cuenta cuenta =
                new CuentaCorporativa(generarCvu(),
                                      alias,
                                      usuario,
                                      cuitEmpresa);

        usuario.agregarCuenta(cuenta);

        return cuenta.obtenerCvu();
    }

    @Override
    public double obtenerSaldoDisponible(String cvu) {

        Cuenta cuenta = buscarCuenta(cvu);

        if (cuenta == null) {
            throw new RuntimeException("Cuenta inexistente");
        }

        return cuenta.consultarSaldo();
    }

    @Override
    public void realizarTransferencia(String cvuOrigen,
                                      String cvuDestino,
                                      double monto) {

        Cuenta origen = buscarCuenta(cvuOrigen);

        Cuenta destino = buscarCuenta(cvuDestino);

        if (origen == null || destino == null) {
            throw new RuntimeException("Cuenta inexistente");
        }

        Transferencia transferencia =
                new Transferencia(origen,
                                  destino,
                                  monto);

        historial.add(transferencia);
    }

    @Override
    public List<String> consultarHistorialGlobal() {

        List<String> lista = new ArrayList<>();

        for (Actividad actividad : historial) {

            lista.add(actividad.toString());
        }

        return lista;
    }

    private Usuario buscarUsuario(String dni) {

        for (Usuario usuario : usuarios) {

            if (usuario.sosElUsuario(dni)) {
                return usuario;
            }
        }

        return null;
    }

    private Empresa buscarEmpresa(String cuit) {

        for (Empresa empresa : empresas) {

            if (empresa.sosLaEmpresa(cuit)) {
                return empresa;
            }
        }

        return null;
    }

    private Cuenta buscarCuenta(String cvu) {

        for (Usuario usuario : usuarios) {

            Cuenta cuenta = usuario.buscarCuenta(cvu);

            if (cuenta != null) {
                return cuenta;
            }
        }

        return null;
    }

    private String generarCvu() {

        return "CVU" + System.currentTimeMillis();
    }

	@Override
	public void registrarEmpresa(String cuit, String nombreFantasia, String telefono, String email,
			String nombreContacto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void agregarPersonaAutorizada(String cuitEmpresa, String dniAutorizado) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<String> obtenerCuentas(String dniUsuario) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int realizarInversionRentaFija(String dni, String cvu, double monto, int plazoDias) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int realizarInversionDivisa(String dni, String cvu, double monto, int plazoDias, String divisa,
			double tasa) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int realizarInversionLiquidez(String dni, String cvu, double monto, int plazoDias) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void precancelarInversion(String dni, String cvu, int idInversion) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String consultarCvu(String alias) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<String> consultarHistorialCuenta(String cvu) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<String> consultarHistorialUsuario(String dniUsuario) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public double obtenerTotalInvertido(String dniUsuario) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public List<String> cuentasConMayorVolumen(int cantidadTop) {
		// TODO Auto-generated method stub
		return null;
	}
}