package universidad;

public class Main {
    public static void main(String[] args) {
        
        // 1. Crear universidad
        Universidad universidad = new Universidad("Universidad Nacional");
        
        // 2. Crear 3 profesores
        Profesor prof1 = new Profesor("P001", "Dr. Juan Pérez", "Matemáticas");
        Profesor prof2 = new Profesor("P002", "Dra. María López", "Programación");
        Profesor prof3 = new Profesor("P003", "Dr. Carlos Ruiz", "Bases de Datos");
        
        // 3. Crear 5 cursos
        Curso curso1 = new Curso("C001", "Álgebra Lineal");
        Curso curso2 = new Curso("C002", "Programación I");
        Curso curso3 = new Curso("C003", "Programación II");
        Curso curso4 = new Curso("C004", "Base de Datos I");
        Curso curso5 = new Curso("C005", "Cálculo I");
        
        // Agregar a la universidad
        universidad.agregarProfesor(prof1);
        universidad.agregarProfesor(prof2);
        universidad.agregarProfesor(prof3);
        
        universidad.agregarCurso(curso1);
        universidad.agregarCurso(curso2);
        universidad.agregarCurso(curso3);
        universidad.agregarCurso(curso4);
        universidad.agregarCurso(curso5);
        
        // 4. Asignar profesores a cursos
        System.out.println("\n== 4) Asignando profesores a cursos ==");
        universidad.asignarProfesorACurso("C001", "P001");
        universidad.asignarProfesorACurso("C005", "P001");
        universidad.asignarProfesorACurso("C002", "P002");
        universidad.asignarProfesorACurso("C003", "P002");
        universidad.asignarProfesorACurso("C004", "P003");
        
        // 5. Listar cursos con su profesor
        System.out.println("\n== 5) Listado de cursos ==");
        universidad.listarCursos();
        
        // Listar profesores con sus cursos
        System.out.println("\n== 5) Listado de profesores ==");
        universidad.listarProfesores();
        prof1.listarCursos();
        prof2.listarCursos();
        prof3.listarCursos();
        
        // 6. Cambiar profesor de un curso
        System.out.println("\n== 6) Cambiar profesor del curso C002 ==");
        System.out.println("Antes:");
        curso2.mostrarInfo();
        universidad.asignarProfesorACurso("C002", "P003");
        System.out.println("Después:");
        curso2.mostrarInfo();
        prof2.listarCursos();
        prof3.listarCursos();
        
        // 7. Eliminar un curso
        System.out.println("\n== 7) Eliminar curso C004 ==");
        universidad.eliminarCurso("C004");
        prof3.listarCursos();
        universidad.listarCursos();
        
        // 8. Eliminar un profesor
        System.out.println("\n== 8) Eliminar profesor P001 ==");
        universidad.eliminarProfesor("P001");
        System.out.println("Cursos que quedaron sin profesor:");
        universidad.listarCursos();
        
        // 9. Mostrar reporte
        System.out.println("\n== 9) Reporte de cursos por profesor ==");
        universidad.mostrarReporteCursosPorProfesor();
    }
}
