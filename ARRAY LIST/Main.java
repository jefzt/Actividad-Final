import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GestorProductos gestor = new GestorProductos();

        int opcion = 1;

        while (opcion == 1) {
            System.out.print("ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Nombre:");
            String nombre = sc.nextLine();

            System.out.print("Precio:");
            double precio = sc.nextDouble();

            System.out.print("Stock:");
            int stock = sc.nextInt();
            sc.nextLine();

            System.out.print("Tipo de limpieza:");
            String tipo = sc.nextLine();

            ProductoLimpieza p = new ProductoLimpieza(id, nombre, precio, stock, tipo);
            gestor.agregarProducto(p);

            System.out.print("1 para agregar otro, 2 para salir:");
            opcion = sc.nextInt();
            sc.nextLine();
        }

        for (int i = 0; i < gestor.getProductos().size(); i++) {
            Producto p = gestor.getProductos().get(i);
            System.out.println(
                p.getId() + " Producto ID: " + p.getNombre() + " Nombre: " + p.getPrecio() + "Precio: " + p.getCantidadEnStock() + "Stock: ");
        }
    }
}
