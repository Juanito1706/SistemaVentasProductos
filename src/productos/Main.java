package productos;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class Main {

    static ArrayList<Producto> listaProductos = new ArrayList<>();
    static ArrayList<Vendedor> listaVendedores = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("Leyendo archivos...");
        readProductsFile();
        readSalesmenFile();
        readSalesFile();

        System.out.println("\n=== RESUMEN DE VENDEDORES ===");
        for (Vendedor v : listaVendedores) {
            System.out.println(v);
            for (Venta venta : v.getVentas()) {
                System.out.println("   " + venta);
            }
        }
    }

    public static void readProductsFile() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("products.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] partes = line.split(";");
                String id = partes[0];
                String nombre = partes[1];
                double precio = Double.parseDouble(partes[2]);

                Producto producto = new Producto(id, nombre, precio);
                listaProductos.add(producto);
            }

            br.close();

            System.out.println("Productos leídos correctamente:");
            for (Producto p : listaProductos) {
                System.out.println(p);
            }

        } catch (Exception e) {
            System.out.println("Error leyendo products.txt: " + e.getMessage());
        }
    }

    public static void readSalesmenFile() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("salesmen_info.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] partes = line.split(";");
                String tipoDoc = partes[0];
                String numDoc = partes[1];
                String nombres = partes[2];
                String apellidos = partes[3];

                Vendedor vendedor = new Vendedor(tipoDoc, numDoc, nombres, apellidos);
                listaVendedores.add(vendedor);
            }

            br.close();

            System.out.println("Vendedores leídos correctamente:");
            for (Vendedor v : listaVendedores) {
                System.out.println(v);
            }

        } catch (Exception e) {
            System.out.println("Error leyendo salesmen_info.txt: " + e.getMessage());
        }
    }

    public static void readSalesFile() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("sales_1001026882.txt"));
            String line = br.readLine();

            if (line == null) {
                System.out.println("El archivo de ventas está vacío.");
                br.close();
                return;
            }

            // Primera línea: documento del vendedor
            String[] header = line.split(";");
            String docVendedor = header[1];
            System.out.println("Leyendo ventas del vendedor con documento: " + docVendedor);

            // Buscar el vendedor correspondiente
            Vendedor vendedor = buscarVendedorPorDocumento(docVendedor);
            if (vendedor == null) {
                System.out.println("No se encontró el vendedor con documento: " + docVendedor);
                br.close();
                return;
            }

            double totalVendido = 0;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                String idProducto = parts[0];
                int cantidad = Integer.parseInt(parts[1]);

                double precio = getProductPrice(idProducto);
                double subtotal = precio * cantidad;
                totalVendido += subtotal;

                // Crear una venta y agregarla al vendedor
                Venta venta = new Venta(idProducto, cantidad, subtotal);
                vendedor.agregarVenta(venta);
            }

            System.out.println("TOTAL VENDIDO POR " + docVendedor + ": $" + totalVendido);
            br.close();

        } catch (Exception e) {
            System.out.println("Error leyendo archivo de ventas: " + e.getMessage());
        }
    }

    public static double getProductPrice(String idProducto) {
        for (Producto p : listaProductos) {
            if (p.getId().equalsIgnoreCase(idProducto)) {
                return p.getPrecio();
            }
        }
        return 0;
    }

    public static Vendedor buscarVendedorPorDocumento(String doc) {
        for (Vendedor v : listaVendedores) {
            if (v.getNumDoc().equals(doc)) {
                return v;
            }
        }
        return null;
    }
}
