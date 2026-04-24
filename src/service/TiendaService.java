package service;

import model.*;
import exception.CantidadInvalidaException;
import java.util.*;

public class TiendaService {
    private List<Producto> catalogo = new ArrayList<>();
    private Map<Integer, Integer> carrito = new HashMap<>();
    private List<ReglaDescuento> reglas = new ArrayList<>();

    public TiendaService() {
        // Datos iniciales
        catalogo.add(new Producto(1, "Laptop", "Tech", 1000.0));
        catalogo.add(new Producto(2, "Mouse", "Tech", 20.0));
        reglas.add(new DescuentoMonto(500, 10)); // 10% si > 500
    }

    // --- MÉTODOS ADMIN ---
    public void crearProducto(Producto p) { catalogo.add(p); }
    
    public void editarProducto(int id, String nom, String cat, double pre) {
        for(Producto p : catalogo) {
            if(p.getId() == id) {
                p.setNombre(nom); p.setCategoria(cat); p.setPrecio(pre);
                return;
            }
        }
    }

    public void eliminarProducto(int id) { catalogo.removeIf(p -> p.getId() == id); }
    public List<Producto> getCatalogo() { return catalogo; }

    // --- MÉTODOS USUARIO ---
    public void agregarAlCarrito(int id, int cant) throws CantidadInvalidaException {
        if (cant <= 0) throw new CantidadInvalidaException("La cantidad debe ser > 0");
        if (catalogo.stream().noneMatch(p -> p.getId() == id)) throw new NoSuchElementException("ID no encontrado");
        carrito.put(id, carrito.getOrDefault(id, 0) + cant);
    }

    public void confirmarCompra() {
        if (carrito.isEmpty()) { 
            System.out.println("El carrito está vacío."); 
            return; 
        }

        double totalBase = 0;
        List<Producto> productosEnCarrito = new ArrayList<>();
        
        // Usamos un bucle tradicional para evitar el error de "effectively final"
        for (Map.Entry<Integer, Integer> entry : carrito.entrySet()) {
            Optional<Producto> productoOpt = catalogo.stream()
                .filter(prod -> prod.getId() == entry.getKey())
                .findFirst();
            
            if (productoOpt.isPresent()) {
                Producto p = productoOpt.get();
                totalBase += p.getPrecio() * entry.getValue();
                productosEnCarrito.add(p);
            }
        }

        // Cálculo de descuentos
        double totalDesc = 0;
        for (ReglaDescuento regla : reglas) {
            totalDesc += regla.calcularDescuento(totalBase, productosEnCarrito);
        }

        System.out.println("\n--- RESUMEN DE COMPRA ---");
        System.out.println("Total Base: $" + totalBase);
        System.out.println("Descuentos aplicados: $" + totalDesc);
        System.out.println("TOTAL FINAL: $" + (totalBase - totalDesc));
        
        carrito.clear(); // Vaciar carrito tras la compra
        System.out.println("¡Gracias por su compra!");
    }

    public List<ReglaDescuento> getReglas() { return reglas; }
}