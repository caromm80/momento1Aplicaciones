public class CentroVeterinario {
    private int idCentroVeterinario;
    private String nombreCentroVeterinario;
    private String nit;
    private String tipoDePersona;
    private String representanteLegal;
    private String direccion;
    private String correoElectronico;
    private String horarioAtencion;
    // private String contacto1;
    // private String cargo1;
    // private String telefono1;
    // private String contacto2;
    // private String cargo2;
    // private String telefono2;

    // lo voy a cambiar de acuerdo a lo que usted nos suirió querido profesor, acerca de hacer una nueva tabla de contactos

    public CentroVeterinario() {}

    public CentroVeterinario(int idCentroVeterinario, String nombreCentroVeterinario, String nit, String tipoDePersona,
                              String representanteLegal, String direccion, String correoElectronico,
                              String horarioAtencion, String contacto1, String cargo1, String telefono1,
                              String contacto2, String cargo2, String telefono2) {
        this.idCentroVeterinario = idCentroVeterinario;
        this.nombreCentroVeterinario = nombreCentroVeterinario;
        this.nit = nit;
        this.tipoDePersona = tipoDePersona;
        this.representanteLegal = representanteLegal;
        this.direccion = direccion;
        this.correoElectronico = correoElectronico;
        this.horarioAtencion = horarioAtencion;
        // this.contacto1 = contacto1;
        // this.cargo1 = cargo1;
        // this.telefono1 = telefono1;
        // this.contacto2 = contacto2;
        // this.cargo2 = cargo2;
        // this.telefono2 = telefono2;
    }

    public int getIdCentroVeterinario() { return idCentroVeterinario; }
    public void setIdCentroVeterinario(int idCentroVeterinario) { this.idCentroVeterinario = idCentroVeterinario; }

    public String getNombreCentroVeterinario() { return nombreCentroVeterinario; }
    public void setNombreCentroVeterinario(String nombreCentroVeterinario) { this.nombreCentroVeterinario = nombreCentroVeterinario; }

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

//     public String getContacto1() { return contacto1; }
//     public void setContacto1(String contacto1) { this.contacto1 = contacto1; }

//     public String getCargo1() { return cargo1; }
//     public void setCargo1(String cargo1) { this.cargo1 = cargo1; }

//     public String getTelefono1() { return telefono1; }
//     public void setTelefono1(String telefono1) { this.telefono1 = telefono1; }

//     public String getContacto2() { return contacto2; }
//     public void setContacto2(String contacto2) { this.contacto2 = contacto2; }

//     public String getCargo2() { return cargo2; }
//     public void setCargo2(String cargo2) { this.cargo2 = cargo2; }

//     public String getTelefono2() { return telefono2; }
//     public void setTelefono2(String telefono2) { this.telefono2 = telefono2; }
}
