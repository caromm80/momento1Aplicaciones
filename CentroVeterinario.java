public class CentroVeterinario extends Entidad implements Registrable {
    private String nit;
    private String tipoDePersona;
    private String representanteLegal;
    private String direccion;
    private String correoElectronico;
    private String horarioAtencion;
     public CentroVeterinario() {
        super(0, "");
    }

    public CentroVeterinario(int idCentroVeterinario, String nombreCentroVeterinario, String nit, String tipoDePersona,
                              String representanteLegal, String direccion, String correoElectronico,
                              String horarioAtencion) {
        super(idCentroVeterinario, nombreCentroVeterinario);
        this.nit = nit;
        this.tipoDePersona = tipoDePersona;
        this.representanteLegal = representanteLegal;
        this.direccion = direccion;
        this.correoElectronico = correoElectronico;
        this.horarioAtencion = horarioAtencion;
    }

    @Override
    public void registrar() {
        System.out.println("Centro Veterinario registrado: " + nombre);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Centro: " + nombre + ", NIT: " + nit + ", Tipo: " + tipoDePersona);
    }

    public String getNit() { return nit; }
    public void setNit(String nit) { this.nit = nit; }

    public String getTipoDePersona() { return tipoDePersona; }
    public void setTipoDePersona(String tipoDePersona) { this.tipoDePersona = tipoDePersona; }

    public String getRepresentanteLegal() { return representanteLegal; }
    public void setRepresentanteLegal(String representanteLegal) { this.representanteLegal = representanteLegal; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCorreoElectronico() { return correoElectronico; }
    public void setCorreoElectronico(String correoElectronico) { this.correoElectronico = correoElectronico; }

    public String getHorarioAtencion() { return horarioAtencion; }
    public void setHorarioAtencion(String horarioAtencion) { this.horarioAtencion = horarioAtencion; }


}
