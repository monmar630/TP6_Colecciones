package bibliotecaylibros;

public class Main {
    public static void main(String[] args) {
        
        // 1. Crear biblioteca
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");
        
        // 2. Crear autores
        Autor autor1 = new Autor("A001", "Gabriel García Márquez", "Colombiano");
        Autor autor2 = new Autor("A002", "Jorge Luis Borges", "Argentino");
        Autor autor3 = new Autor("A003", "Isabel Allende", "Chilena");
        
        // 3. Agregar 5 libros
        biblioteca.agregarLibro("ISBN001", "Cien años de soledad", 1967, autor1);
        biblioteca.agregarLibro("ISBN002", "El Aleph", 1949, autor2);
        biblioteca.agregarLibro("ISBN003", "La casa de los espíritus", 1982, autor3);
        biblioteca.agregarLibro("ISBN004", "Ficciones", 1944, autor2);
        biblioteca.agregarLibro("ISBN005", "El amor en los tiempos del cólera", 1985, autor1);
        
        // 4. Listar todos los libros
        System.out.println("\n== 4) Listar todos los libros ==");
        biblioteca.listarLibros();
        
        // 5. Buscar un libro por ISBN
        System.out.println("\n== 5) Buscar libro por ISBN (ISBN002) ==");
        Libro libroBuscado = biblioteca.buscarLibroPorIsbn("ISBN002");
        if (libroBuscado != null) {
            libroBuscado.mostrarInfo();
        }
        
        // 6. Filtrar libros por año
        System.out.println("\n== 6) Filtrar libros por año 1985 ==");
        biblioteca.filtrarLibrosPorAnio(1985);
        
        // 7. Eliminar un libro
        System.out.println("\n== 7) Eliminar libro ISBN003 ==");
        biblioteca.eliminarLibro("ISBN003");
        biblioteca.listarLibros();
        
        // 8. Mostrar cantidad total
        System.out.println("\n== 8) Cantidad total de libros ==");
        System.out.println("Total: " + biblioteca.obtenerCantidadLibros() + " libros");
        
        // 9. Mostrar autores disponibles
        System.out.println("\n== 9) Autores disponibles ==");
        biblioteca.mostrarAutoresDisponibles();
    }
}
