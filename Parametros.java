public class Parametros {
    private int idParametro;
    private String examen;
    private String nombreParametro;
    private String unidades;
    private String referenciaCaninos;
    private String referenciaFelinos;
    private String referenciaAviar;
    private String referenciaLagomorfo;
    private String referenciaBovino;
    private String referenciaEquino;

    public Parametros() {}

    public Parametros(int idParametro, String examen, String nombreParametro, String unidades,
                      String referenciaCaninos, String referenciaFelinos, String referenciaAviar,
                      String referenciaLagomorfo, String referenciaBovino, String referenciaEquino) {
        this.idParametro = idParametro;
        this.examen = examen;
        this.nombreParametro = nombreParametro;
        this.unidades = unidades;
        this.referenciaCaninos = referenciaCaninos;
        this.referenciaFelinos = referenciaFelinos;
        this.referenciaAviar = referenciaAviar;
        this.referenciaLagomorfo = referenciaLagomorfo;
        this.referenciaBovino = referenciaBovino;
        this.referenciaEquino = referenciaEquino;
    }

    public int getIdParametro() { return idParametro; }
    public void setIdParametro(int idParametro) { this.idParametro = idParametro; }

    public String getExamen() { return examen; }
    public void setExamen(String examen) { this.examen = examen; }

    public String getNombreParametro() { return nombreParametro; }
    public void setNombreParametro(String nombreParametro) { this.nombreParametro = nombreParametro; }

    public String getUnidades() { return unidades; }
    public void setUnidades(String unidades) { this.unidades = unidades; }

    public String getReferenciaCaninos() { return referenciaCaninos; }
    public void setReferenciaCaninos(String referenciaCaninos) { this.referenciaCaninos = referenciaCaninos; }

    public String getReferenciaFelinos() { return referenciaFelinos; }
    public void setReferenciaFelinos(String referenciaFelinos) { this.referenciaFelinos = referenciaFelinos; }

    public String getReferenciaAviar() { return referenciaAviar; }
    public void setReferenciaAviar(String referenciaAviar) { this.referenciaAviar = referenciaAviar; }

    public String getReferenciaLagomorfo() { return referenciaLagomorfo; }
    public void setReferenciaLagomorfo(String referenciaLagomorfo) { this.referenciaLagomorfo = referenciaLagomorfo; }

    public String getReferenciaBovino() { return referenciaBovino; }
    public void setReferenciaBovino(String referenciaBovino) { this.referenciaBovino = referenciaBovino; }

    public String getReferenciaEquino() { return referenciaEquino; }
    public void setReferenciaEquino(String referenciaEquino) { this.referenciaEquino = referenciaEquino; }
}
