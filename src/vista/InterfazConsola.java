package vista;

import controlador.ControladorClientes;
import modelo.Cliente;
import modelo.ResultadoCarga;

import java.util.List;
import java.util.Scanner;

public class InterfazConsola {
    private final ControladorClientes controlador;
    private final Scanner scanner;

    public InterfazConsola() {
        this.controlador = new ControladorClientes();
        this.scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n==========================================");
            System.out.println("   SISTEMA DE GESTIÓN DE CLIENTES (CSV)");
            System.out.println("==========================================");
            System.out.println("1. Cargar archivo clientes.csv");
            System.out.println("2. Buscar cliente por ID");
            System.out.println("3. Listar clientes por ciudad");
            System.out.println("4. Listar clientes ordenados por edad (menor a mayor)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            String entrada = scanner.nextLine().trim();
            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Entrada inválida. Por favor ingrese un número del menú.");
                continue;
            }

            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingrese la ruta del archivo (Enter para usar 'clientes.csv'): ");
                    String ruta = scanner.nextLine().trim();
                    if (ruta.isEmpty()) {
                        ruta = "clientes.csv";
                    }
                    cargarArchivo(ruta);
                }
                case 2 -> {
                    if (!verificarCarga()) break;
                    System.out.print("Ingrese el ID del cliente a buscar: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        buscarPorID(id);
                    } catch (NumberFormatException e) {
                        System.out.println("⚠️  El ID debe ser un número entero.");
                    }
                }
                case 3 -> {
                    if (!verificarCarga()) break;
                    System.out.print("Ingrese el nombre de la ciudad: ");
                    String ciudad = scanner.nextLine().trim();
                    if (ciudad.isEmpty()) {
                        System.out.println("⚠️  La ciudad no puede estar vacía.");
                    } else {
                        listarPorCiudad(ciudad);
                    }
                }
                case 4 -> {
                    if (!verificarCarga()) break;
                    listarOrdenadoPorEdad();
                }
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("⚠️  Opción no válida. Intente nuevamente.");
            }
        }
    }

    private boolean verificarCarga() {
        if (!controlador.hayDatosCargados()) {
            System.out.println("⚠️  Primero debe cargar el archivo CSV (Opción 1).");
            return false;
        }
        return true;
    }

    public void cargarArchivo(String ruta) {
        System.out.println("\nProcesando archivo: " + ruta + "...");
        ResultadoCarga resultado = controlador.importarClientes(ruta);
        mostrarResumenYErrores(resultado.getClientesValidos().size(), resultado.getErrores());
    }

    public void mostrarResumenYErrores(int validos, List<String> errores) {
        System.out.println("------------------------------------------");
        System.out.println("✅ Registros válidos cargados en memoria: " + validos);
        System.out.println("❌ Registros inválidos ignorados: " + errores.size());
        System.out.println("------------------------------------------");

        if (!errores.isEmpty()) {
            System.out.print("¿Desea ver el detalle de los errores encontrados? (s/n): ");
            String resp = scanner.nextLine().trim().toLowerCase();
            if (resp.equals("s") || resp.equals("si")) {
                System.out.println("\n--- REPORTE DE ERRORES ---");
                for (String err : errores) {
                    System.out.println("  • " + err);
                }
            }
        }
    }

    public void buscarPorID(int id) {
        Cliente cliente = controlador.consultarClienteID(id);
        mostrarCliente(cliente);
    }

    public void mostrarCliente(Cliente cliente) {
        if (cliente == null) {
            System.out.println("🔍 No se encontró ningún cliente con ese ID.");
        } else {
            System.out.println("\n--- CLIENTE ENCONTRADO ---");
            System.out.println(cliente);
        }
    }

    public void listarPorCiudad(String ciudad) {
        List<Cliente> filtrados = controlador.obtenerClientesCiudad(ciudad);
        System.out.println("\n--- CLIENTES EN " + ciudad.toUpperCase() + " (" + filtrados.size() + " encontrados) ---");
        mostrarListado(filtrados);
    }

    public void listarOrdenadoPorEdad() {
        List<Cliente> ordenados = controlador.obtenerClientesOrdenEdad();
        System.out.println("\n--- CLIENTES ORDENADOS POR EDAD (" + ordenados.size() + " registros) ---");
        mostrarListado(ordenados);
    }

    public void mostrarListado(List<Cliente> clientes) {
        if (clientes.isEmpty()) {
            System.out.println("No hay registros para mostrar con ese criterio.");
            return;
        }
        for (Cliente c : clientes) {
            System.out.println(c);
        }
    }
}