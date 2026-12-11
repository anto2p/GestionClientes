package datos;

import modelo.Cliente;
import modelo.ResultadoCarga;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LectorCSV {
    private final String separador;

    public LectorCSV() {
        this.separador = ",";
    }

    public LectorCSV(String separador) {
        this.separador = separador;
    }

    public ResultadoCarga leerYValidarCSV(String ruta) {
        List<Cliente> clientesValidos = new ArrayList<>();
        List<String> errores = new ArrayList<>();
        Set<Integer> idsRegistrados = new HashSet<>();

        try (BufferedReader br = new BufferedReader(new FileReader(ruta, StandardCharsets.UTF_8))) {
            String linea;
            int numLinea = 0;

            while ((linea = br.readLine()) != null) {
                numLinea++;

                // Omitir cabecera si existe en la primera línea
                if (numLinea == 1 && linea.toLowerCase().startsWith("id,")) {
                    continue;
                }

                // Omitir líneas completamente en blanco pero reportarlas
                if (linea.trim().isEmpty()) {
                    errores.add("Línea " + numLinea + ": Fila vacía.");
                    continue;
                }

                separarValidosYReportarErrores(linea, numLinea, clientesValidos, errores, idsRegistrados);
            }
        } catch (IOException e) {
            errores.add("Error crítico al leer el archivo '" + ruta + "': " + e.getMessage());
        }

        return new ResultadoCarga(clientesValidos, errores);
    }

    private void separarValidosYReportarErrores(String linea, int numLinea,
                                                List<Cliente> validos, List<String> errores,
                                                Set<Integer> idsRegistrados) {
        // El parámetro -1 evita que split descarte columnas vacías al final (ej: "1,Juan,a@b.com,Quito,")
        String[] columnas = linea.split(separador, -1);

        if (columnas.length != 5) {
            errores.add("Línea " + numLinea + ": Cantidad de columnas inválida (" + columnas.length + " encontradas, se esperaban 5) -> [" + linea + "]");
            return;
        }

        String idStr = columnas[0].trim();
        String nombre = columnas[1].trim();
        String email = columnas[2].trim();
        String ciudad = columnas[3].trim();
        String edadStr = columnas[4].trim();

        String motivoError = validarCampos(idStr, nombre, email, ciudad, edadStr, idsRegistrados);

        if (motivoError == null) {
            int id = Integer.parseInt(idStr);
            int edad = Integer.parseInt(edadStr);
            idsRegistrados.add(id);
            validos.add(new Cliente(id, nombre, email, ciudad, edad));
        } else {
            errores.add("Línea " + numLinea + ": " + motivoError + " -> [" + linea + "]");
        }
    }

    public String validarCampos(String idStr, String nombre, String email, String ciudad, String edadStr, Set<Integer> idsRegistrados) {
        if (idStr.isEmpty() || nombre.isEmpty() || email.isEmpty() || ciudad.isEmpty() || edadStr.isEmpty()) {
            return "Uno o más campos están vacíos";
        }

        int id;
        try {
            id = Integer.parseInt(idStr);
            if (id <= 0) {
                return "El ID debe ser un entero positivo (" + idStr + ")";
            }
            if (idsRegistrados.contains(id)) {
                return "ID duplicado (" + id + ")";
            }
        } catch (NumberFormatException e) {
            return "El ID no es un número entero válido ('" + idStr + "')";
        }

        if (!email.contains("@") || !email.contains(".") || email.startsWith("@") || email.endsWith("@")) {
            return "Formato de email inválido ('" + email + "')";
        }

        int edad;
        try {
            edad = Integer.parseInt(edadStr);
            if (edad < 1 || edad > 120) {
                return "Edad fuera de rango lógico (1-120): " + edad;
            }
        } catch (NumberFormatException e) {
            return "La edad no es un número entero válido ('" + edadStr + "')";
        }

        return null; // null significa que todos los campos son válidos
    }
}