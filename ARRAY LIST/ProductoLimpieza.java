public class ProductoLimpieza extends Producto {

    private String tipo;

    public ProductoLimpieza(int id, String nombre, double precio, int cantidadEnStock, String tipo) {
        super(id, nombre, precio, cantidadEnStock);
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }
}
