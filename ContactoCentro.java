public class ContactoCentro extends Persona implements Registrable {
    private int idContacto;
    private int idCentroVeterinario;
    private String cargo;

    public ContactoCentro(int idContacto, int idCentroVeterinario, String nombre, String telefono, String correoElectronico, String cargo) {
        super(nombre, telefono, correoElectronico);
        this.idContacto = idContacto;
        this.idCentroVeterinario = idCentroVeterinario;
        this.cargo = cargo;
    }

    public int getIdContacto() { return idContacto; }
    public int getIdCentroVeterinario() { return idCentroVeterinario; }
    public String getCargo() { return cargo; }

    @Override
    public void registrar() {
        System.out.println("Contacto registrado: " + nombre + " (" + cargo + ")");
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Contacto: " + nombre + ", Cargo: " + cargo + ", Tel: " + telefono + ", Email: " + correoElectronico);
    }
}
