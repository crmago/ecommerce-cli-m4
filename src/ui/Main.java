package ui;

import service.TiendaService;
import model.Producto;
import java.util.Scanner;

public class Main {
    private static TiendaService service = new TiendaService();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int op = -1;
        while (op != 0) {
            System.out.println("\n--- E-COMMERCE ---\n1) ADMIN\n2) USUARIO\n0) Salir");
            op = sc.nextInt();
            if (op == 1) menuAdmin();
            else if (op == 2) menuUsuario();
        }
    }

    private static void menuAdmin() {
        System.out.println("1) Listar | 2) Crear | 3) Eliminar");
        int op = sc.nextInt();
        if(op == 1) service.getCatalogo().forEach(System.out::println);
        if(op == 2) {
            System.out.println("ID, Nombre, Cat, Precio:");
            service.crearProducto(new Producto(sc.nextInt(), sc.next(), sc.next(), sc.nextDouble()));
        }
        if(op == 3) { System.out.println("ID a eliminar:"); service.eliminarProducto(sc.nextInt()); }
    }

    private static void menuUsuario() {
        System.out.println("1) Listar | 2) Agregar | 3) Ver Descuentos | 4) Confirmar");
        int op = sc.nextInt();
        try {
            if (op == 1) service.getCatalogo().forEach(System.out::println);
            if (op == 2) {
                System.out.print("ID y Cantidad: ");
                service.agregarAlCarrito(sc.nextInt(), sc.nextInt());
            }
            if (op == 3) service.getReglas().forEach(r -> System.out.println(r.getDescripcion()));
            if (op == 4) service.confirmarCompra();
        } catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
    }
}