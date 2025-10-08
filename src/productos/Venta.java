package productos;

public class Venta {
    private String idProducto;
    private int cantidad;
    private double subtotal;

    public Venta(String idProducto, int cantidad, double subtotal) {
        this.idProducto = idProducto;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
    }

    public String getIdProducto() {
        return idProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public String toString() {
        return idProducto + " x" + cantidad + " = $" + subtotal;
    }
}
