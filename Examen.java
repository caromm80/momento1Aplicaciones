public class Examen {
    private int idExamen;
    private String nombreExamen;
    private String tipoDeMuestra;
    private String estabilidad;
    private String estabilidadCentrifugada;
    private String tiempoDeReporte;
    private String laboratorioProceso;

    public Examen() {}

    public Examen(int idExamen, String nombreExamen, String tipoDeMuestra, String estabilidad,
                  String estabilidadCentrifugada, String tiempoDeReporte, String laboratorioProceso) {
        this.idExamen = idExamen;
        this.nombreExamen = nombreExamen;
        this.tipoDeMuestra = tipoDeMuestra;
        this.estabilidad = estabilidad;
        this.estabilidadCentrifugada = estabilidadCentrifugada;
        this.tiempoDeReporte = tiempoDeReporte;
        this.laboratorioProceso = laboratorioProceso;
    }

    public int getIdExamen() { return idExamen; }
    public void setIdExamen(int idExamen) { this.idExamen = idExamen; }

    public String getNombreExamen() { return nombreExamen; }
    public void setNombreExamen(String nombreExamen) { this.nombreExamen = nombreExamen; }

    public String getTipoDeMuestra() { return tipoDeMuestra; }
    public void setTipoDeMuestra(String tipoDeMuestra) { this.tipoDeMuestra = tipoDeMuestra; }

    public String getEstabilidad() { return estabilidad; }
    public void setEstabilidad(String estabilidad) { this.estabilidad = estabilidad; }

    public String getEstabilidadCentrifugada() { return estabilidadCentrifugada; }
    public void setEstabilidadCentrifugada(String estabilidadCentrifugada) { this.estabilidadCentrifugada = estabilidadCentrifugada; }

    public String getTiempoDeReporte() { return tiempoDeReporte; }
    public void setTiempoDeReporte(String tiempoDeReporte) { this.tiempoDeReporte = tiempoDeReporte; }

    public String getLaboratorioProceso() { return laboratorioProceso; }
    public void setLaboratorioProceso(String laboratorioProceso) { this.laboratorioProceso = laboratorioProceso; }

    public void simularProcesoExamen() {
        System.out.println("Procesando el examen: " + nombreExamen + "...");
        try {
            Thread.sleep(4000); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("El examen " + nombreExamen + " ha finalizado su procesamiento.");
    }
}
