package casopractico1;
// Main.java
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        // 1) Crear y agregar al menos cinco productos (distintas categorias)
        Producto p1 = new Producto("P001", "Arroz 1kg", 800.0, 50, CategoriaProducto.ALIMENTOS);
        Producto p2 = new Producto("P002", "Auriculares", 2500.0, 15, CategoriaProducto.ELECTRONICA);
        Producto p3 = new Producto("P003", "Remera", 1200.0, 30, CategoriaProducto.ROPA);
        Producto p4 = new Producto("P004", "Licuadora", 4500.0, 8, CategoriaProducto.HOGAR);
        Producto p5 = new Producto("P005", "Fideo 500g", 600.0, 100, CategoriaProducto.ALIMENTOS);

        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);
        inventario.agregarProducto(p3);
        inventario.agregarProducto(p4);
        inventario.agregarProducto(p5);

        // 2) Listar todos los productos
        System.out.println("== 2) Listado de productos ==");
        inventario.listarProductos();
        System.out.println();

        // 3) Buscar un producto por ID y mostrar su información
        System.out.println("== 3) Buscar producto por ID (P002) ==");
        Producto buscado = inventario.buscarProductoPorId("P002");
        if (buscado != null) buscado.mostrarInfo();
        else System.out.println("Producto no encontrado.");
        System.out.println();

        // 4) Filtrar por categoria (ALIMENTOS)
        System.out.println("== 4) Filtrar por categoria (ALIMENTOS) ==");
        List<Producto> alimentos = inventario.filtrarPorCategoria(CategoriaProducto.ALIMENTOS);
        alimentos.forEach(Producto::mostrarInfo);
        System.out.println();

        // 5) Eliminar un producto por ID (P003) y listar restantes
        System.out.println("== 5) Eliminar producto P003 y listar productos restantes ==");
        boolean eliminado = inventario.eliminarProducto("P003");
        System.out.println("Eliminado P003? " + eliminado);
        inventario.listarProductos();
        System.out.println();

        // 6) Actualizar stock de un producto existente (P002 -> 20)
        System.out.println("== 6) Actualizar stock de P002 a 20 ==");
        boolean actualizado = inventario.actualizarStock("P002", 20);
        System.out.println("Actualizado? " + actualizado);
        Producto p2actual = inventario.buscarProductoPorId("P002");
        if (p2actual != null) p2actual.mostrarInfo();
        System.out.println();

        // 7) Mostrar el total de stock disponible
        System.out.println("== 7) Total de stock disponible ==");
        int totalStock = inventario.obtenerTotalStock();
        System.out.println("Total unidades en stock: " + totalStock);
        System.out.println();

        // 8) Obtener y mostrar el producto con mayor stock
        System.out.println("== 8) Producto con mayor stock ==");
        Producto mayorStock = inventario.obtenerProductoConMayorStock();
        if (mayorStock != null) mayorStock.mostrarInfo();
        else System.out.println("Inventario vacío.");
        System.out.println();

        // 9) Filtrar productos con precio entre $1000 y $3000
        System.out.println("== 9) Productos con precio entre $1000 y $3000 ==");
        List<Producto> rangoPrecio = inventario.filtrarProductosPorPrecio(1000, 3000);
        rangoPrecio.forEach(Producto::mostrarInfo);
        System.out.println();

        // 10) Mostrar categorias disponibles con descripciones
        System.out.println("== 10) Categorias disponibles ==");
        inventario.mostrarCategoriasDisponibles();
        System.out.println();
    }
}

