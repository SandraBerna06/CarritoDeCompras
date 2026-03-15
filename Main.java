/**
 * Clase principal del programa.
 * 
 * Se encarga de ejecutar un ejemplo de uso
 * del carrito de compras añadiendo y eliminando productos.
 */
public class Main {

    /**
     * Punto de entrada del programa.
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {

        try {

            CarritoDeCompras carrito = new CarritoDeCompras();

            Item camiseta = new Item("Camiseta", 20.99, 2);
            Item pantalones = new Item("Pantalones", 34.99, 1);

            carrito.agregarItem(camiseta);
            carrito.agregarItem(pantalones);

            carrito.imprimirDetalle();

            carrito.removerItem("Camiseta");

            System.out.println("\nTras eliminar camiseta:");
            carrito.imprimirDetalle();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }

    }
}