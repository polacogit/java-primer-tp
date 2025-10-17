public class main {
    public static void main(String[] args) {
        // Crear carrera
        carrera ingenieria = new carrera("Ingeniería");

        // Crear estudiantes
        estudiante e1 = new estudiante ("Juan", "Pérez", 20, "Ingeniería");
        estudiante e2 = new estudiante ("Ana", "López", 22, "Ingeniería");

        // Crear materias
        materia m1 = new materia ("Matemática", "MAT101", 6, 9);
        materia m2 = new materia ("Programación", "PROG101", 8, 8);
        materia m3 = new materia("Física", "FIS101", 5, 7);

        // Asignar materias a los estudiantes
        e1.agregarMateria(m1);
        e1.agregarMateria(m2);

        e2.agregarMateria(m1);
        e2.agregarMateria(m3);

        // Calcular promedios
        e1.calcularPromedio();
        e2.calcularPromedio();

        // Agregar estudiantes a la carrera
        ingenieria.agregarEstudiante(e1);
        ingenieria.agregarEstudiante(e2);

        // Mostrar datos
        ingenieria.listarEstudiantes();

        // Buscar estudiante
        estudiante buscado = ingenieria.buscarEstudiante("Juan");
        if(buscado != null) {
            System.out.println("Encontrado: " + buscado.getNombre());
            System.out.println("Materias de " + buscado.getNombre() + ":");
            buscado.mostrarMaterias();
        }
    }
}