package universidad;

import java.util.ArrayList;
import java.util.List;

public class Profesor {
    private String id;
    private String nombre;
    private String especialidad;
    private List<Curso> cursos;
    
    public Profesor(String id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.cursos = new ArrayList<>();
    }
    
    public String getId() {
        return id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getEspecialidad() {
        return especialidad;
    }
    
    public List<Curso> getCursos() {
        return cursos;
    }
    
    // SINCRONIZACIÓN: agregar curso al profesor
    public void agregarCurso(Curso curso) {
        if (!cursos.contains(curso)) {
            cursos.add(curso);
            // Sincronizar el lado del curso
            if (curso.getProfesor() != this) {
                curso.setProfesor(this);
            }
        }
    }
    
    // SINCRONIZACIÓN: quitar curso del profesor
    public void eliminarCurso(Curso curso) {
        if (cursos.contains(curso)) {
            cursos.remove(curso);
            // Sincronizar el lado del curso
            if (curso.getProfesor() == this) {
                curso.setProfesor(null);
            }
        }
    }
    
    public void listarCursos() {
        System.out.println("\n=== Cursos de " + nombre + " ===");
        if (cursos.isEmpty()) {
            System.out.println("No tiene cursos asignados");
        } else {
            for (Curso curso : cursos) {
                System.out.println("- " + curso.getCodigo() + ": " + curso.getNombre());
            }
        }
    }
    
    public void mostrarInfo() {
        System.out.println("ID: " + id + " | Profesor: " + nombre + 
                         " | Especialidad: " + especialidad + 
                         " | Cursos: " + cursos.size());
    }
}