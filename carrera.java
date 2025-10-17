import java.util.ArrayList;

public class carrera {
    private String nombre;
    private ArrayList<estudiante> estudiantes;

    public carrera (String nombre) {
        this.nombre = nombre;
        estudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public void listarEstudiantes() {
        System.out.println("Estudiantes de la carrera " + nombre + ":");
        for(estudiante e : estudiantes) {
            System.out.println(e.getNombre() + " " + e.getApellido() + " | Promedio: " + e.getPromedio());
        }
    }

    public estudiante buscarEstudiante(String nombre) {
        for(estudiante e : estudiantes) {
            if(e.getNombre().equalsIgnoreCase(nombre)) {
                return e;
            }
        }
        return null;
    }
}