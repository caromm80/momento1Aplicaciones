public class PacienteExamen {
    private int idPacienteExamen;
    private int codigoPaciente;
    private int idExamen;
    private String fechaToma;
    private String observaciones;

    public PacienteExamen() {}

    public PacienteExamen(int idPacienteExamen, int codigoPaciente, int idExamen, String fechaToma, String observaciones) {
        this.idPacienteExamen = idPacienteExamen;
        this.codigoPaciente = codigoPaciente;
        this.idExamen = idExamen;
        this.fechaToma = fechaToma;
        this.observaciones = observaciones;
    }

    public int getIdPacienteExamen() { return idPacienteExamen; }
    public void setIdPacienteExamen(int idPacienteExamen) { this.idPacienteExamen = idPacienteExamen; }

    public int getCodigoPaciente() { return codigoPaciente; }
    public void setCodigoPaciente(int codigoPaciente) { this.codigoPaciente = codigoPaciente; }

    public int getIdExamen() { return idExamen; }
    public void setIdExamen(int idExamen) { this.idExamen = idExamen; }

    public String getFechaToma() { return fechaToma; }
    public void setFechaToma(String fechaToma) { this.fechaToma = fechaToma; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}
