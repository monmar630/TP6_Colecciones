package bibliotecaylibros;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nombre;
    private List<Libro> libros;
    
    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
    }
    
    public void agregarLibro(String isbn, String titulo, int anioPublicacion, Autor autor) {
        Libro libro = new Libro(isbn, titulo, anioPublicacion, autor);
        libros.add(libro);
        System.out.println("Libro agregado: " + titulo);
    }
    
    public void listarLibros() {
        System.out.println("\n=== Libros en " + nombre + " ===");
        for (Libro libro : libros) {
            libro.mostrarInfo();
            System.out.println();
        }
    }
    
    public Libro buscarLibroPorIsbn(String isbn) {
        for (Libro libro : libros) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }
        return null;
    }
    
    public void eliminarLibro(String isbn) {
        Libro libro = buscarLibroPorIsbn(isbn);
        if (libro != null) {
            libros.remove(libro);
            System.out.println("Libro eliminado: " + libro.getTitulo());
        } else {
            System.out.println("Libro no encontrado");
        }
    }
    
    public int obtenerCantidadLibros() {
        return libros.size();
    }
    
    public void filtrarLibrosPorAnio(int anio) {
        System.out.println("\n=== Libros publicados en " + anio + " ===");
        for (Libro libro : libros) {
            if (libro.getAnioPublicacion() == anio) {
                libro.mostrarInfo();
                System.out.println();
            }
        }
    }
    
    public void mostrarAutoresDisponibles() {
        System.out.println("\n=== Autores disponibles ===");
        List<String> autoresMostrados = new ArrayList<>();
        for (Libro libro : libros) {
            String nombreAutor = libro.getAutor().getNombre();
            if (!autoresMostrados.contains(nombreAutor)) {
                libro.getAutor().mostrarInfo();
                autoresMostrados.add(nombreAutor);
            }
        }
    }
}
