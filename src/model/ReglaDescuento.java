package model;

import java.util.List;

public interface ReglaDescuento {
    double calcularDescuento(double totalBase, List<Producto> productos);
    String getDescripcion();
}