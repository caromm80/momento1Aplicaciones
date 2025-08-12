public class ExamenParametros {
    private int idExamen;
    private int idParametro;

    public ExamenParametros() {}

    public ExamenParametros(int idExamen, int idParametro) {
        this.idExamen = idExamen;
        this.idParametro = idParametro;
    }

    public int getIdExamen() { return idExamen; }
    public void setIdExamen(int idExamen) { this.idExamen = idExamen; }

    public int getIdParametro() { return idParametro; }
    public void setIdParametro(int idParametro) { this.idParametro = idParametro; }
}
