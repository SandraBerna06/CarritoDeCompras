import java.util.HashMap;
import java.util.Map;

/**
 * Representa un carrito de compras que contiene varios productos (Item).
 * 
 * Permite:
 * - añadir productos
 * - eliminar productos
 * - listar los productos
 * - calcular el total de la compra
 */
public class CarritoDeCompras {

    private Map<String, Item> items;

    /** Símbolo de la moneda utilizado */
    public static final String MONEDA = "€";

    /** Cabecera del listado del carrito */
    public static final String CABECERA = "Detalle del carrito";

    /**
     * Constructor que inicializa la estructura de almacenamiento.
     */
    public CarritoDeCompras() {
        items = new HashMap<>();
    }

    /**
     * Añade un item al carrito.
     * 
     * Si el item ya existe, se incrementa su cantidad.
     * 
     * @param item producto que se quiere añadir
     */
    public void agregarItem(Item item) {

        if (items.containsKey(item.getNombre())) {

            Item existente = items.get(item.getNombre());

            existente.setCantidad(
                    existente.getCantidad() + item.getCantidad()
            );

        } else {
            items.put(item.getNombre(), item);
        }
    }

    /**
     * Elimina un producto del carrito.
     * 
     * @param nombre nombre del producto a eliminar
     * @throws IllegalArgumentException si el producto no existe
     */
    public void removerItem(String nombre) {

        if (!items.containsKey(nombre)) {
            throw new IllegalArgumentException(
                    "El item " + nombre + " no existe en el carrito."
            );
        }

        items.remove(nombre);
    }

    /**
     * Calcula el total del carrito sumando
     * los subtotales de todos los items.
     * 
     * @return total de la compra
     */
    public double calcularTotal() {

        double total = 0;

        for (Item item : items.values()) {
            total += item.calcularSubtotal();
        }

        return total;
    }

    /**
     * Muestra todos los productos del carrito.
     */
    public void listarItems() {

        for (Item item : items.values()) {
            System.out.println(item);
        }

    }

    /**
     * Imprime el detalle completo del carrito,
     * incluyendo todos los productos y el total.
     */
    public void imprimirDetalle() {

        System.out.println(CABECERA);
        System.out.println("----------------");

        listarItems();

        System.out.println("----------------");
        System.out.println("Total: " + MONEDA + calcularTotal());
    }
}