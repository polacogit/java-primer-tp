import java.util.ArrayList;

public class universidad {
    private String nombre;
    private String direccion;
    private ArrayList<Estudiante> estudiantes;

    public universidad(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        estudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public void listarEstudiantes() {
        System.out.println("universidad " + nombre + " - Estudiantes:");
        for(estudiante e : estudiantes) {
            System.out.println(e.getNombre() + " " + e.getApellido());
        }
    }
}
 