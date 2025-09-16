package cl.zunigaindustries.gestiondeinventariojava;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private HashMap<String, Producto> productos;
    
    public Inventario() {
        productos = new HashMap<>();
    }
    
    public void agregarProducto(Producto producto) {
        /*Esto lo agregué ya que la prueba unitaria del test me indicó que no se estaba
        trabajando bien los casos con valores nulos*/
        if (producto == null) {
            System.out.println("Error: No se puede agregar un producto nulo.");
            return;
        }
        productos.put(producto.getCodigo(), producto);
        System.out.println("Producto agregado: " + producto.getNombre());
    }
    
    public void eliminarProducto(String codigo) {
        Producto eliminado = productos.remove(codigo);
        if (eliminado != null) {
            System.out.println("Producto eliminado: " + eliminado.getNombre());
        } else {
            System.out.println("Producto con código " + codigo + " no encontrado.");
        }
    }
    
    public Producto buscarProductoPorCodigo(String codigo) {
        return productos.get(codigo);
    }
    
    public List<Producto> buscarProductosPorNombre(String nombre) {
        List<Producto> resultados = new ArrayList<>();

        if (nombre == null) {
            return resultados; /* esto lo implemente por la prueba unitaria
                                ya que controla el retorno de una lista lista 
                                vacía si el nombre es nulo*/
        }

        String nombreLower = nombre.toLowerCase();
        for (Producto producto : productos.values()) {
            if (producto.getNombre().toLowerCase().contains(nombreLower)) {
                resultados.add(producto);
            }
        }
        return resultados;
    }
    
    public List<Producto> listarProductos() {
        return new ArrayList<>(productos.values());
    }
    
    public void generarInformeInventario() {
        System.out.println("\n=== INFORME DE INVENTARIO ===");
        System.out.println("Total de productos: " + productos.size());
        System.out.println("--------------------------------");
        
        for (Producto producto : productos.values()) {
            System.out.println(producto.obtenerDescripcionDetallada());
            System.out.println("--------------------------------");
        }
    }
}