package cl.zunigaindustries.gestiondeinventariojava;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {
    
    private Producto producto;
    
    @BeforeEach
    void setUp() {
        producto = new Producto("P001", "Laptop HP", "Laptop HP 15-dw1004la", 850000.0, 10);
    }
    
    @Test
    void testCreacionProducto() {
        assertNotNull(producto, "El producto no debería ser nulo");
        assertEquals("P001", producto.getCodigo(), "El código del producto no coincide");
        assertEquals("Laptop HP", producto.getNombre(), "El nombre del producto no coincide");
        assertEquals("Laptop HP 15-dw1004la", producto.getDescripcion(), "La descripción del producto no coincide");
        assertEquals(850000.0, producto.getPrecio(), 0.01, "El precio del producto no coincide");
        assertEquals(10, producto.getCantidadStock(), "El stock del producto no coincide");
    }
    
    @Test
    void testActualizarPrecio() {
        // Actualizar el precio
        producto.actualizarPrecio(79900.00);
        
        // Verificar que el precio se actualizó correctamente
        assertEquals(79900.00, producto.getPrecio(), 0.01, "El precio no se actualizó correctamente");
    }
    
    @Test
    void testActualizarCantidadStock() {
        // Actualiza la cantidad en el stock
        producto.setCantidadStock(15);
        
        // Verificar que el stock se actualizó correctamente
        assertEquals(15, producto.getCantidadStock(), "El stock no se actualizó correctamente");
    }
    
    @Test
    void testActualizarNombre() {
        // Actualiza el nombre
        producto.setNombre("Laptop HP Actualizada");
        
        // Verifica que el nombre se actualizó correctamente
        assertEquals("Laptop HP Actualizada", producto.getNombre(), "El nombre no se actualizó correctamente");
    }
    
    @Test
    void testActualizarDescripcion() {
        // Actualiza la descripción
        producto.setDescripcion("Laptop HP 15-dw1004la con SSD 512GB");
        
        // Verifica que la descripción se actualizó correctamente
        assertEquals("Laptop HP 15-dw1004la con SSD 512GB", producto.getDescripcion(), "La descripción no se actualizó correctamente");
    }
    
    @Test
    void testObtenerDescripcionDetallada() {
        // Se obtiene la descripción detallada
        String descripcionDetallada = producto.obtenerDescripcionDetallada();
        
        // Verifica que la descripción contiene toda la información esperada
        assertTrue(descripcionDetallada.contains("Código: P001"), "La descripción detallada debe contener el código");
        assertTrue(descripcionDetallada.contains("Nombre: Laptop HP"), "La descripción detallada debe contener el nombre");
        assertTrue(descripcionDetallada.contains("Descripción: Laptop HP 15-dw1004la"), "La descripción detallada debe contener la descripción");
        assertTrue(descripcionDetallada.contains("Precio: $850000.0"), "La descripción detallada debe contener el precio");
        assertTrue(descripcionDetallada.contains("Stock: 10"), "La descripción detallada debe contener el stock");
    }
    
    @Test
    void testConstructorConParametrosNulos() {
        // Verifica que el constructor maneja correctamente los parámetros nulos
        Producto productoSinDescripcion = new Producto("P002", "Teclado", null, 50000.0, 20);
        assertNull(productoSinDescripcion.getDescripcion(), "La descripción debería ser nula");
        
        Producto productoSinNombre = new Producto("P003", null, "Teclado mecánico", 50000.0, 20);
        assertNull(productoSinNombre.getNombre(), "El nombre debería ser nulo");
    }
}