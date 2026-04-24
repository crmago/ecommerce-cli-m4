package model;

import java.util.List;

public class DescuentoMonto implements ReglaDescuento {
    private double min;
    private double porcentaje;

    public DescuentoMonto(double min, double porcentaje) {
        this.min = min;
        this.porcentaje = porcentaje;
    }

    @Override
    public double calcularDescuento(double totalBase, List<Producto> productos) {
        return (totalBase >= min) ? totalBase * (porcentaje / 100) : 0;
    }

    @Override
    public String getDescripcion() {
        return "Descuento del " + porcentaje + "% en compras superiores a $" + min;
    }
}