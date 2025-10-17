import java.util.ArrayList;

public class estudiante {
    private String nombre;
    private String apellido;
    private int edad;
    private String carrera;
    private double promedio;
    private ArrayList<materia> materias;

    // Constructor vacío
    public estudiante() {
        materias = new ArrayList<>();
    }

    // Constructor con parámetros
    public estudiante(String nombre, String apellido, int edad, String carrera) {
        this();
        setNombre(nombre);
        setApellido(apellido);
        setEdad(edad);
        this.carrera = carrera;
    }

    // Getters y Setters con validaciones
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if(nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        }
    }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) {
        if(apellido != null && !apellido.trim().isEmpty()) {
            this.apellido = apellido;
        }
    }

    public int getEdad() { return edad; }
    public void setEdad(int edad) {
        if(edad > 16) {
            this.edad = edad;
        }
    }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    public double getPromedio() { return promedio; }
    public void setPromedio(double promedio) {
        if(promedio >= 0 && promedio <= 10) {
            this.promedio = promedio;
        }
    }

    // Métodos de materias
    public void agregarMateria(materia materia) {
        materias.add(materia);
    }

    public double calcularPromedio() {
        if(materias.isEmpty()) return 0;
        double suma = 0;
        for(materia m : materias) {
            suma += m.getCalificacion();
        }
        this.promedio = suma / materias.size();
        return this.promedio;
    }

    public void mostrarMaterias() {
        for(materia m : materias) {
            System.out.println("- " + m.getNombre() + " | Nota: " + m.getCalificacion());
        }
    }
}