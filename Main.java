import java.util.ArrayList;

public class Main {
        public static void main(String[] args) {
                ArrayList<Examen> examenes = new ArrayList<>();
                ArrayList<Pacientes> pacientes = new ArrayList<>();
                ArrayList<CentroVeterinario> centros = new ArrayList<>();
                ArrayList<Parametros> parametros = new ArrayList<>();
                ArrayList<Resultados> resultados = new ArrayList<>();

                Examen examen1 = new Examen(1, "Hemograma", "Sangre", "24h", "12h", "2 días", "Lab Central");

                Pacientes paciente1 = new Pacientes(
                                1001, "Firulais", 1, "HC123", "Dr. Pérez", "Canino", "Labrador",
                                5, "Juan Gómez", "Ninguna", false);

                CentroVeterinario centro1 = new CentroVeterinario(
                                1, "Vet Plus", "900123456", "Natural", "Ana López",
                                "Calle 123", "contacto@vetplus.com", "8am-6pm");


                examenes.add(examen1);
                pacientes.add(paciente1);
                centros.add(centro1);

                System.out.println("Examen registrado: " + examen1.getNombreExamen() +
                                ", Tipo de muestra: " + examen1.getTipoDeMuestra() +
                                ", Estabilidad: " + examen1.getEstabilidad());
                examen1.simularProcesoExamen();

                System.out.println("Paciente registrado: " + paciente1.getNombrePaciente());
                System.out.println("Centro veterinario registrado: " + centro1.getNombre());

        }
}
