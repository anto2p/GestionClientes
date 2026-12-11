package controlador;

import datos.LectorCSV;
import datos.RepositorioMemoria;
import modelo.Cliente;
import modelo.ResultadoCarga;

import java.util.List;

public class ControladorClientes {
    private final LectorCSV lectorCSV;
    private final RepositorioMemoria repositorio;

    public ControladorClientes() {
        this.lectorCSV = new LectorCSV();
        this.repositorio = new RepositorioMemoria();
    }

    public ResultadoCarga importarClientes(String ruta) {
        ResultadoCarga resultado = lectorCSV.leerYValidarCSV(ruta);
        repositorio.guardarEnMemoria(resultado.getClientesValidos());
        return resultado;
    }

    public Cliente consultarClienteID(int id) {
        return repositorio.buscarPorID(id);
    }

    public List<Cliente> obtenerClientesCiudad(String ciudad) {
        return repositorio.filtrarPorCiudad(ciudad);
    }

    public List<Cliente> obtenerClientesOrdenEdad() {
        return repositorio.ordenarPorEdadAscendente();
    }

    public boolean hayDatosCargados() {
        return !repositorio.estaVacio();
    }
}