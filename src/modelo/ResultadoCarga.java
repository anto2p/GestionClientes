package modelo;

import java.util.List;

public class ResultadoCarga {
    private List<Cliente> clientesValidos;
    private List<String> errores;

    public ResultadoCarga(List<Cliente> clientesValidos, List<String> errores) {
        this.clientesValidos = clientesValidos;
        this.errores = errores;
    }

    public List<Cliente> getClientesValidos() {
        return clientesValidos;
    }

    public List<String> getErrores() {
        return errores;
    }
}