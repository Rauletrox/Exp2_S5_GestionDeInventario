package cl.zunigaindustries.gestiondeinventariojava;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class InventarioTest {
    
    private Inventario inventario;
    private Producto producto1;
    private Producto producto2;
    private Producto producto3;
    
    @BeforeEach
    void setUp() {
        inventario = new Inventario();
        
        /*Aquí creamos productos de prueba como una pequeña base de datos
        pero en una situación real cargaríamos una base de datos o archivo csv*/
        producto1 = new Producto("P001", "Laptop HP", "Laptop HP 15-dw1004la", 850000.0, 10);
        producto2 = new Producto("P002", "Teclado Mecánico", "Teclado Mecánico RGB", 75000.0, 25);
        producto3 = new Producto("P003", "Mouse Inalámbrico", "Mouse Logitech MX Master 3", 99000.0, 15);
    }
    
    @Test
    void testAgregarProducto() {
        // Agregamos el producto al inventario
        inventario.agregarProducto(producto1);
        
        // Verificaremos que el producto se agregó de forma correcta
        Producto productoEncontrado = inventario.buscarProductoPorCodigo("P001");
        assertNotNull(productoEncontrado, "El producto debería existir en el inventario");
        assertEquals("Laptop HP", productoEncontrado.getNombre(), "El nombre del producto no coincide");
        
        // Verificaremos que el inventario contiene el producto
        List<Producto> todosLosProductos = inventario.listarProductos();
        assertEquals(1, todosLosProductos.size(), "El inventario debería tener 1 producto");
        assertTrue(todosLosProductos.contains(producto1), "El inventario debería contener el producto agregado");
    }
    
    @Test
    void testAgregarProductoNulo() {
        // Intenta agregar un producto que se encuentra nulo
        inventario.agregarProducto(null);
        
        // Verifica que el inventario se mantiene aun vacío
        List<Producto> todosLosProductos = inventario.listarProductos();
        assertEquals(0, todosLosProductos.size(), "El inventario debería estar vacío después de intentar agregar un producto nulo");
    }
    
    @Test
    void testAgregarProductoConMismoCodigo() {
        // Agrega un producto
        inventario.agregarProducto(producto1);
        
        // Aqui creamos otro producto con el mismo código
        Producto productoDuplicado = new Producto("P001", "Laptop Dell", "Laptop Dell Inspiron 15", 900000.0, 8);
        
        // Agrega el producto duplicado
        inventario.agregarProducto(productoDuplicado);
        
        // Verificamos que el producto original fue reemplazado
        Producto productoEncontrado = inventario.buscarProductoPorCodigo("P001");
        assertNotNull(productoEncontrado, "El producto debería existir en el inventario");
        assertEquals("Laptop Dell", productoEncontrado.getNombre(), "El producto original debería haber sido reemplazado");
        
        // Verificamos que solo hay un producto en el inventario
        List<Producto> todosLosProductos = inventario.listarProductos();
        assertEquals(1, todosLosProductos.size(), "El inventario debería tener solo 1 producto");
    }
    
    @Test
    void testEliminarProducto() {
        // Agregamos el productos al inventario
        inventario.agregarProducto(producto1);
        inventario.agregarProducto(producto2);
        
        // Verificamos que hay 2 productos en el inventario
        assertEquals(2, inventario.listarProductos().size(), "El inventario debería tener 2 productos");
        
        // Eliminar un producto
        inventario.eliminarProducto("P001");
        
        // Verificaremos que el producto fue eliminado
        assertNull(inventario.buscarProductoPorCodigo("P001"), "El producto eliminado no debería existir en el inventario");
        
        // Verificaremos que el otro producto sigue existiendo
        assertNotNull(inventario.buscarProductoPorCodigo("P002"), "El otro producto debería seguir existiendo en el inventario");
        
        // Verificaremos que el inventario ahora tiene 1 producto
        assertEquals(1, inventario.listarProductos().size(), "El inventario debería tener 1 producto después de eliminar uno");
    }
    
    @Test
    void testEliminarProductoInexistente() {
        // Agregamos un producto al inventario
        inventario.agregarProducto(producto1);
        
        // Verificamos que hay 1 producto en el inventario
        assertEquals(1, inventario.listarProductos().size(), "El inventario debería tener 1 producto");
        
        // Intentaremos de eliminar un producto que no existe
        inventario.eliminarProducto("P999");
        
        // Verificamos que el inventario sigue teniendo 1 producto
        assertEquals(1, inventario.listarProductos().size(), "El inventario debería seguir teniendo 1 producto después de intentar eliminar uno inexistente");
    }
    
    @Test
    void testBuscarProductoPorCodigo() {
        // Agregamos un productos al inventario
        inventario.agregarProducto(producto1);
        inventario.agregarProducto(producto2);
        
        // Buscaremos un producto existente
        Producto productoEncontrado = inventario.buscarProductoPorCodigo("P001");
        assertNotNull(productoEncontrado, "El producto debería existir en el inventario");
        assertEquals("Laptop HP", productoEncontrado.getNombre(), "El nombre del producto no coincide");
        
        // Buscaremos un producto que no existe
        Producto productoNoEncontrado = inventario.buscarProductoPorCodigo("P999");
        assertNull(productoNoEncontrado, "El producto no debería existir en el inventario");
    }
    
    @Test
    void testBuscarProductosPorNombre() {
        // Agregamos unos productos al inventario
        inventario.agregarProducto(producto1);
        inventario.agregarProducto(producto2);
        inventario.agregarProducto(producto3);
        
        // Buscaremos un productos por nombre (Aquí usaremos una coincidencia exacta)
        List<Producto> resultados = inventario.buscarProductosPorNombre("Teclado Mecánico");
        assertEquals(1, resultados.size(), "Debería encontrarse 1 producto con el nombre exacto");
        assertEquals("P002", resultados.get(0).getCodigo(), "El código del producto encontrado no coincide");
        
        // Buscaremos un productos por parte del nombre (aquí se usa una coincidencia parcial)
        List<Producto> resultadosParciales = inventario.buscarProductosPorNombre("Laptop");
        assertEquals(1, resultadosParciales.size(), "Debería encontrarse 1 producto con 'Laptop' en el nombre");
        assertEquals("P001", resultadosParciales.get(0).getCodigo(), "El código del producto encontrado no coincide");
        
        // Buscaremos un productos que no existen
        List<Producto> resultadosVacios = inventario.buscarProductosPorNombre("Tablet");
        assertTrue(resultadosVacios.isEmpty(), "No deberían encontrarse productos con 'Tablet' en el nombre");
        
        // Buscaremos con cadena vacía
        List<Producto> resultadosCadenaVacia = inventario.buscarProductosPorNombre("");
        assertEquals(3, resultadosCadenaVacia.size(), "Deberían encontrarse todos los productos con cadena vacía");
        
        // Buscaremos con null
        List<Producto> resultadosNull = inventario.buscarProductosPorNombre(null);
        assertTrue(resultadosNull.isEmpty(), "Debería devolver una lista vacía al buscar con null");
    }
    
    @Test
    void testListarProductos() {
        // Verificaremos que el inventario está vacío inicialmente
        assertTrue(inventario.listarProductos().isEmpty(), "El inventario debería estar vacío inicialmente");
        
        // Agregamos productos al inventario
        inventario.agregarProducto(producto1);
        inventario.agregarProducto(producto2);
        
        // Verificaremos que el inventario tiene 2 productos
        List<Producto> todosLosProductos = inventario.listarProductos();
        assertEquals(2, todosLosProductos.size(), "El inventario debería tener 2 productos");
        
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
    void testListarProductosInventarioVacio() {
        // Verificaremos que el inventario está vacío
        List<Producto> productos = inventario.listarProductos();
        assertTrue(productos.isEmpty(), "El inventario debería estar vacío");
    }
    
    @Test
    void testGenerarInformeInventario() {
        // Agregarremos productos al inventario
        inventario.agregarProducto(producto1);
        inventario.agregarProducto(producto2);
        
        
        /*No poderemos probar directamente la salida por consola, pero lo que si podemos 
        hacer, es verificar que el método no laza excepciones*/
        assertDoesNotThrow(() -> inventario.generarInformeInventario());
    }
}