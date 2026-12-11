package datos;

import modelo.Cliente;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class RepositorioMemoria {
    private List<Cliente> listaClientes;

    public RepositorioMemoria() {
        this.listaClientes = new ArrayList<>();
    }

    public void guardarEnMemoria(List<Cliente> clientesValidos) {
        this.listaClientes = new ArrayList<>(clientesValidos);
    }

    public boolean estaVacio() {
        return listaClientes.isEmpty();
    }

    public int totalRegistros() {
        return listaClientes.size();
    }

    // Consulta 1: Buscar cliente por ID
    public Cliente buscarPorID(int id) {
        for (Cliente c : listaClientes) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    // Consulta 2: Listar clientes por ciudad específica (insensible a mayúsculas/tildes básicas)
    public List<Cliente> filtrarPorCiudad(String ciudad) {
        if (ciudad == null || ciudad.trim().isEmpty()) {
            return new ArrayList<>();
        }
        String ciudadBuscada = ciudad.trim().toLowerCase();
        return listaClientes.stream()
                .filter(c -> c.getCiudad().toLowerCase().equals(ciudadBuscada))
                .collect(Collectors.toList());
    }

    // Consulta 3: Listar todos los clientes ordenados por edad (menor a mayor)
    public List<Cliente> ordenarPorEdadAscendente() {
        List<Cliente> copiaOrdenada = new ArrayList<>(listaClientes);
        copiaOrdenada.sort(Comparator.comparingInt(Cliente::getEdad));
        return copiaOrdenada;
    }
}