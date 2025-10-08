package productos;

import java.util.ArrayList;

public class Vendedor {
    private String tipoDoc;
    private String numDoc;
    private String nombres;
    private String apellidos;
    private double totalVendido;
    private ArrayList<Venta> ventas; // nueva lista de ventas

    public Vendedor(String tipoDoc, String numDoc, String nombres, String apellidos) {
        this.tipoDoc = tipoDoc;
        this.numDoc = numDoc;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.totalVendido = 0;
        this.ventas = new ArrayList<>();
    }

    public void agregarVenta(Venta venta) {
        ventas.add(venta);
        totalVendido += venta.getSubtotal();
    }

    public String getNumDoc() {
        return numDoc;
    }

    public double getTotalVendido() {
        return totalVendido;
    }

    public ArrayList<Venta> getVentas() {
        return ventas;
    }

    @Override
    public String toString() {
        return nombres + " " + apellidos + " - Total Ventas: $" + totalVendido;
    }
}

