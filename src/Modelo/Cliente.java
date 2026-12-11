package modelo;

public class Cliente {
    private int id;
    private String nombre;
    private String email;
    private String ciudad;
    private int edad;

    public Cliente(int id, String nombre, String email, String ciudad, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.ciudad = ciudad;
        this.edad = edad;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getCiudad() { return ciudad; }
    public int getEdad() { return edad; }

    @Override
    public String toString() {
        return String.format("ID: %-5d | Nombre: %-25s | Email: %-28s | Ciudad: %-15s | Edad: %d",
                id, nombre, email, ciudad, edad);
    }
}