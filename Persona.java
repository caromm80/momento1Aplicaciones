public class Persona {
    protected String nombre;
    protected String telefono;
    protected String correoElectronico;

    public Persona(String nombre, String telefono, String correoElectronico) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.correoElectronico = correoElectronico;
    }

    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getCorreoElectronico() { return correoElectronico; }
}
