/**
 * Representa un producto que puede añadirse a un carrito de compras.
 * 
 * Cada item contiene:
 * - nombre del producto
 * - precio unitario
 * - cantidad comprada
 * 
 * La clase incluye validaciones para evitar precios negativos,
 * precios excesivos o cantidades inválidas.
 */
public class Item {

    private String nombre;
    private double precio;
    private int cantidad;

    /** Precio mínimo permitido */
    public static final double PRECIO_MIN = 0.01;

    /** Precio máximo permitido */
    public static final double PRECIO_MAX = 10000.0;

    /**
     * Constructor de la clase Item.
     * 
     * @param nombre Nombre del producto
     * @param precio Precio unitario del producto
     * @param cantidad Cantidad comprada
     * @throws IllegalArgumentException si los valores no son válidos
     */
    public Item(String nombre, double precio, int cantidad) {
        setNombre(nombre);
        setPrecio(precio);
        setCantidad(cantidad);
    }

    /**
     * Obtiene el nombre del producto.
     * 
     * @return nombre del producto
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del producto.
     * 
     * @param nombre nombre del producto
     * @throws IllegalArgumentException si el nombre está vacío
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }

    /**
     * Obtiene el precio del producto.
     * 
     * @return precio del producto
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Establece el precio del producto.
     * 
     * @param precio precio del producto
     * @throws IllegalArgumentException si el precio está fuera del rango permitido
     */
    public void setPrecio(double precio) {
        if (precio < PRECIO_MIN || precio > PRECIO_MAX) {
            throw new IllegalArgumentException(
                    "Precio fuera de rango (" + PRECIO_MIN + " - " + PRECIO_MAX + ")");
        }
        this.precio = precio;
    }

    /**
     * Obtiene la cantidad del producto.
     * 
     * @return cantidad comprada
     */
    public int getCantidad() {
        return cantidad;
    }

    /**
     * Establece la cantidad del producto.
     * 
     * @param cantidad cantidad comprada
     * @throws IllegalArgumentException si la cantidad es menor o igual a 0
     */
    public void setCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0");
        }
        this.cantidad = cantidad;
    }

    /**
     * Calcula el subtotal del producto multiplicando
     * el precio por la cantidad.
     * 
     * @return subtotal del item
     */
    public double calcularSubtotal() {
        return precio * cantidad;
    }

    /**
     * Devuelve una representación en texto del item.
     * 
     * @return información formateada del producto
     */
    @Override
    public String toString() {
        return nombre + " | Precio: €" + precio +
                " | Cantidad: " + cantidad +
                " | Subtotal: €" + calcularSubtotal();
    }
}