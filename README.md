# Sistema Local de Gestión y Consulta de Clientes (CSV)

Sistema autónomo desarrollado en **Java estándar (JDK 17+)** sin dependencias externas ni bases de datos, diseñado para cargar, validar y consultar registros de clientes en memoria desde un archivo CSV.

## Arquitectura del Proyecto
* `modelo`: Entidades `Cliente` y `ResultadoCarga`.
* `datos`: `LectorCSV` (validación línea por línea y reporte de errores) y `RepositorioMemoria` (búsquedas y ordenamiento en memoria).
* `controlador`: `ControladorClientes` (orquestación entre vista y capa de datos).
* `vista`: `InterfazConsola` (menú interactivo por consola).
* `util`: `GeneradorCSV` (script auxiliar para generar +1,000 registros con errores intencionales).

## Requisitos
* Java Development Kit (**JDK 17** o superior).
* No requiere librerías externas ni gestores de paquetes.

## Ejecución Local
1. Clonar el repositorio:
   ```bash
   git clone <URL_DEL_REPOSITORIO>
   cd GestionClientesCSV