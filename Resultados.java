import java.util.ArrayList;
import java.util.List;

public class Resultados {
    private int idResultado;
    private String tipoExamen;
    private String valor;
    private String unidad;
    private String fecha;
    private static List<Resultados> listaResultados = new ArrayList<>();

    public Resultados(int idResultado, String tipoExamen, String valor, String unidad, String fecha) {
        this.idResultado = idResultado;
        this.tipoExamen = tipoExamen;
        this.valor = valor;
        this.unidad = unidad;
        this.fecha = fecha;
    }

    public void guardarResultado() {
        listaResultados.add(this);
        System.out.println("Resultado guardado: " + tipoExamen + " - " + valor + " " + unidad);
    }

    public static void mostrarResultados() {
        System.out.println("Lista de Resultados:");
        for (Resultados r : listaResultados) {
            System.out.println(r.idResultado + " | " + r.tipoExamen + " | " + r.valor + " " + r.unidad + " | " + r.fecha);
        }
    }

}