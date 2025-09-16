package cl.zunigaindustries.gestiondeinventariojava;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class InventarioTestIntegracion {
    
    private Inventario inventario;
    private Producto producto1;
    private Producto producto2;
    private Producto producto3;
    
    @BeforeEach
    void setUp() {
        inventario = new Inventario();
        
        // Creamos productos de prueba
        producto1 = new Producto("P001", "Laptop HP", "Laptop HP 15-dw1004la", 850000.0, 10);
        producto2 = new Producto("P002", "Teclado Mecánico", "Teclado Mecánico RGB", 75000.0, 25);
        producto3 = new Producto("P003", "Mouse Inalámbrico", "Mouse Logitech MX Master 3", 99000.0, 15);
        
        // Agregamos productos al inventario
        inventario.agregarProducto(producto1);
        inventario.agregarProducto(producto2);
    }
    
    @Test
    void testAgregarProductoYBuscarPorCodigo() {
        // Verificamos que los productos se agregaron correctamente
        Producto encontrado1 = inventario.buscarProductoPorCodigo("P001");
        assertNotNull(encontrado1, "El producto P001 debería existir en el inventario");
        assertEquals("Laptop HP", encontrado1.getNombre(), "El nombre del producto no coincide");
        
        Producto encontrado2 = inventario.buscarProductoPorCodigo("P002");
        assertNotNull(encontrado2, "El producto P002 debería existir en el inventario");
        assertEquals("Teclado Mecánico", encontrado2.getNombre(), "El nombre del producto no coincide");
        
        // Verificamos que un producto no agregado no existe
        Producto noExistente = inventario.buscarProductoPorCodigo("P999");
        assertNull(noExistente, "El producto P999 no debería existir en el inventario");
    }
    
    @Test
    void testBuscarProductosPorNombre() {
        // Agregamos un tercer producto con nombre similar para probar búsqueda
        Producto productoSimilar = new Producto("P004", "Laptop Dell", "Laptop Dell Inspiron 15", 900000.0, 8);
        inventario.agregarProducto(productoSimilar);
        
        // Buscamos productos que contengan "Laptop"
        List<Producto> resultados = inventario.buscarProductosPorNombre("Laptop");
        assertEquals(2, resultados.size(), "Deberían encontrarse 2 productos con 'Laptop' en el nombre");
        
        // Verificamos que los productos encontrados son los correctos
        boolean encontradoHP = false;
        boolean encontradoDell = false;
        
        for (Producto p : resultados) {
            if (p.getCodigo().equals("P001")) encontradoHP = true;
            if (p.getCodigo().equals("P004")) encontradoDell = true;
        }
        
        assertTrue(encontradoHP, "Debería haberse encontrado la Laptop HP");
        assertTrue(encontradoDell, "Debería haberse encontrado la Laptop Dell");
        
        // Buscamos un producto que no existe
        List<Producto> resultadosVacios = inventario.buscarProductosPorNombre("Tablet");
        assertTrue(resultadosVacios.isEmpty(), "No deberían encontrarse productos con 'Tablet' en el nombre");
    }
    
    @Test
    void testEliminarProducto() {
        // Verificamos que el producto existe antes de eliminarlo
        Producto encontrado = inventario.buscarProductoPorCodigo("P001");
        assertNotNull(encontrado, "El producto P001 debería existir antes de eliminarlo");
        
        // Eliminamos el producto
        inventario.eliminarProducto("P001");
        
        // Verificamos que el producto ya no existe
        Producto noEncontrado = inventario.buscarProductoPorCodigo("P001");
        assertNull(noEncontrado, "El producto P001 no debería existir después de eliminarlo");
        
        // Verificamos que el otro producto sigue existiendo
        Producto otroProducto = inventario.buscarProductoPorCodigo("P002");
        assertNotNull(otroProducto, "El producto P002 debería seguir existiendo después de eliminar P001");
        
        // Intentaremos eliminar un producto que no existe
        inventario.eliminarProducto("P999"); // No debería lanzar excepción
    }
    
    @Test
    void testListarProductos() {
        // Tendremos lista de todos los productos
        List<Producto> todosLosProductos = inventario.listarProductos();
        
        // Verificaremos que la lista contiene los productos agregados
        assertEquals(2, todosLosProductos.size(), "Debería haber 2 productos en el inventario");
        
        // Verificaremos que los productos en la lista son los correctos
        boolean encontradoP1 = false;
        boolean encontradoP2 = false;
        
        for (Producto p : todosLosProductos) {
            if (p.getCodigo().equals("P001")) encontradoP1 = true;
            if (p.getCodigo().equals("P002")) encontradoP2 = true;
        }
        
        assertTrue(encontradoP1, "El producto P001 debería estar en la lista");
        assertTrue(encontradoP2, "El producto P002 debería estar en la lista");
    }
    
    @Test
    void testIntegracionCompleta() {
        // Aquí realizaremos una prueba de flujo completo (agregar, buscar, actualizar y eliminar)
        Producto nuevoProducto = new Producto("P005", "Monitor 24\"", "Monitor LED 24 pulgadas", 200000.0, 12);
        
        // 1. Agregar nuevo producto
        inventario.agregarProducto(nuevoProducto);
        
        // 2. Buscar el producto agregado
        Producto encontrado = inventario.buscarProductoPorCodigo("P005");
        assertNotNull(encontrado, "El nuevo producto debería existir en el inventario");
        assertEquals("Monitor 24\"", encontrado.getNombre(), "El nombre del producto no coincide");
        
        // 3. Actualizar el precio del producto
        encontrado.actualizarPrecio(180000.0);
        assertEquals(180000.0, encontrado.getPrecio(), 0.01, "El precio no se actualizó correctamente");
        
        // 4. Eliminar el producto
        inventario.eliminarProducto("P005");
        
        // 5. Verificar que ya no existe
        assertNull(inventario.buscarProductoPorCodigo("P005"), "El producto eliminado no debería existir");
        
        // 6. Verificamos que los productos originales siguen existiendo
        assertNotNull(inventario.buscarProductoPorCodigo("P001"), "El producto P001 debería seguir existiendo");
        assertNotNull(inventario.buscarProductoPorCodigo("P002"), "El producto P002 debería seguir existiendo");
    }
    
    @Test
    void testCoherenciaEstadoInventario() {
        // Verificamos el estado inicial
        assertEquals(2, inventario.listarProductos().size(), "Debería haber 2 productos inicialmente");
        
        // Agregamos un producto y verificar el nuevo estado
        inventario.agregarProducto(producto3);
        assertEquals(3, inventario.listarProductos().size(), "Debería haber 3 productos después de agregar uno");
        
        // Eliminamos un producto y verificar el nuevo estado
        inventario.eliminarProducto("P001");
        assertEquals(2, inventario.listarProductos().size(), "Debería haber 2 productos después de eliminar uno");
        
        // Verificamos que el producto eliminado ya no existe
        assertNull(inventario.buscarProductoPorCodigo("P001"), "El producto eliminado no debería existir");
        
        // Verificamos que los productos restantes son los correctos
        List<Producto> productosRestantes = inventario.listarProductos();
        boolean encontradoP2 = false;
        boolean encontradoP3 = false;
        
        for (Producto p : productosRestantes) {
            if (p.getCodigo().equals("P002")) encontradoP2 = true;
            if (p.getCodigo().equals("P003")) encontradoP3 = true;
        }
        
        assertTrue(encontradoP2, "El producto P002 debería seguir existiendo");
        assertTrue(encontradoP3, "El producto P003 debería seguir existiendo");
    }
}