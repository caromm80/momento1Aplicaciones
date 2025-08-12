public class Pacientes {
    private int codigoPaciente;
    private String nombrePaciente;
    private int idCentroVeterinario;
    private String historiaClinica;
    private String medicoVeterinario;
    private String especie;
    private String raza;
    private int edadEnAnios;
    private String propietario;
    private String observaciones;
    private boolean urgenciaVital;

    public Pacientes() {}

    public Pacientes(int codigoPaciente, String nombrePaciente, int idCentroVeterinario, String historiaClinica,
                     String medicoVeterinario, String especie, String raza, int edadEnAnios, String propietario,
                     String observaciones, boolean urgenciaVital) {
        this.codigoPaciente = codigoPaciente;
        this.nombrePaciente = nombrePaciente;
        this.idCentroVeterinario = idCentroVeterinario;
        this.historiaClinica = historiaClinica;
        this.medicoVeterinario = medicoVeterinario;
        this.especie = especie;
        this.raza = raza;
        this.edadEnAnios = edadEnAnios;
        this.propietario = propietario;
        this.observaciones = observaciones;
        this.urgenciaVital = urgenciaVital;
    }

    public int getCodigoPaciente() { return codigoPaciente; }
    public void setCodigoPaciente(int codigoPaciente) { this.codigoPaciente = codigoPaciente; }

    public String getNombrePaciente() { return nombrePaciente; }
    public void setNombrePaciente(String nombrePaciente) { this.nombrePaciente = nombrePaciente; }

    public int getIdCentroVeterinario() { return idCentroVeterinario; }
    public void setIdCentroVeterinario(int idCentroVeterinario) { this.idCentroVeterinario = idCentroVeterinario; }

    public String getHistoriaClinica() { return historiaClinica; }
    public void setHistoriaClinica(String historiaClinica) { this.historiaClinica = historiaClinica; }

    public String getMedicoVeterinario() { return medicoVeterinario; }
    public void setMedicoVeterinario(String medicoVeterinario) { this.medicoVeterinario = medicoVeterinario; }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }

    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }

    public int getEdadEnAnios() { return edadEnAnios; }
    public void setEdadEnAnios(int edadEnAnios) { this.edadEnAnios = edadEnAnios; }

    public String getPropietario() { return propietario; }
    public void setPropietario(String propietario) { this.propietario = propietario; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public boolean isUrgenciaVital() { return urgenciaVital; }
    public void setUrgenciaVital(boolean urgenciaVital) { this.urgenciaVital = urgenciaVital; }
}
