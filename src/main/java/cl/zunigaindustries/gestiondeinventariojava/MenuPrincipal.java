package cl.zunigaindustries.gestiondeinventariojava;

import java.util.Scanner;
import java.util.List;

public class MenuPrincipal {
    private Inventario inventario;
    private Scanner scanner;
    
    public MenuPrincipal() {
        inventario = new Inventario();
        scanner = new Scanner(System.in);
    }
    
    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n=== SISTEMA DE GESTIÓN DE INVENTARIO ===");
            System.out.println("1. Agregar producto");
            System.out.println("2. Eliminar producto");
            System.out.println("3. Buscar producto por código");
            System.out.println("4. Buscar productos por nombre");
            System.out.println("5. Listar todos los productos");
            System.out.println("6. Generar informe de inventario");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            
            opcion = scanner.nextInt();
            scanner.nextLine(); // para limpia el buffer
            
            switch (opcion) {
                case 1:
                    agregarProducto();
                    break;
                case 2:
                    eliminarProducto();
                    break;
                case 3:
                    buscarPorCodigo();
                    break;
                case 4:
                    buscarPorNombre();
                    break;
                case 5:
                    listarProductos();
                    break;
                case 6:
                    generarInforme();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }
    
    private void agregarProducto() {
        System.out.println("\n--- AGREGAR NUEVO PRODUCTO ---");
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine();
        
        System.out.print("Precio: ");
        double precio = scanner.nextDouble();
        
        System.out.print("Cantidad en stock: ");
        int stock = scanner.nextInt();
        scanner.nextLine(); // para limpiar el buffer
        
        Producto nuevoProducto = new Producto(codigo, nombre, descripcion, precio, stock);
        inventario.agregarProducto(nuevoProducto);
    }
    
    private void eliminarProducto() {
        System.out.println("\n--- ELIMINAR PRODUCTO ---");
        System.out.print("Ingrese el código del producto a eliminar: ");
        String codigo = scanner.nextLine();
        inventario.eliminarProducto(codigo);
    }
    
    private void buscarPorCodigo() {
        System.out.println("\n--- BUSCAR PRODUCTO POR CÓDIGO ---");
        System.out.print("Ingrese el código: ");
        String codigo = scanner.nextLine();
        
        Producto producto = inventario.buscarProductoPorCodigo(codigo);
        if (producto != null) {
            System.out.println("\nProducto encontrado:");
            System.out.println(producto.obtenerDescripcionDetallada());
        } else {
            System.out.println("Producto no encontrado.");
        }
    }
    
    private void buscarPorNombre() {
        System.out.println("\n--- BUSCAR PRODUCTOS POR NOMBRE ---");
        System.out.print("Ingrese el nombre a buscar: ");
        String nombre = scanner.nextLine();
        
        List<Producto> resultados = inventario.buscarProductosPorNombre(nombre);
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron productos.");
        } else {
            System.out.println("\nProductos encontrados (" + resultados.size() + "):");
            for (Producto producto : resultados) {
                System.out.println(producto.obtenerDescripcionDetallada());
                System.out.println("--------------------------------");
            }
        }
    }
    
    private void listarProductos() {
        List<Producto> productos = inventario.listarProductos();
        if (productos.isEmpty()) {
            System.out.println("\nNo hay productos en el inventario.");
        } else {
            System.out.println("\n--- LISTA DE PRODUCTOS ---");
            for (Producto producto : productos) {
                System.out.println(producto.obtenerDescripcionDetallada());
                System.out.println("--------------------------------");
            }
        }
    }
    
    private void generarInforme() {
        inventario.generarInformeInventario();
    }
    
    public static void main(String[] args) {
        MenuPrincipal menu = new MenuPrincipal();
        menu.mostrarMenu();
    }
}