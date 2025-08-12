public class Resultados {
    private int codigoPaciente;
    private int idExamen;
    private int idParametro;
    private String valorResultado;
    private String fechaResultado;

    public Resultados() {}

    public Resultados(int codigoPaciente, int idExamen, int idParametro, String valorResultado, String fechaResultado) {
        this.codigoPaciente = codigoPaciente;
        this.idExamen = idExamen;
        this.idParametro = idParametro;
        this.valorResultado = valorResultado;
        this.fechaResultado = fechaResultado;
    }

    public int getCodigoPaciente() { return codigoPaciente; }
    public void setCodigoPaciente(int codigoPaciente) { this.codigoPaciente = codigoPaciente; }

    public int getIdExamen() { return idExamen; }
    public void setIdExamen(int idExamen) { this.idExamen = idExamen; }

    public int getIdParametro() { return idParametro; }
    public void setIdParametro(int idParametro) { this.idParametro = idParametro; }

    public String getValorResultado() { return valorResultado; }
    public void setValorResultado(String valorResultado) { this.valorResultado = valorResultado; }

    public String getFechaResultado() { return fechaResultado; }
    public void setFechaResultado(String fechaResultado) { this.fechaResultado = fechaResultado; }
}
