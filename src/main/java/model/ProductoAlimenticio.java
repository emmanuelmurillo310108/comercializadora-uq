package model;

import java.time.LocalDate;

public class ProductoAlimenticio extends Producto {

    private LocalDate fechaVencimiento;

    public ProductoAlimenticio(String codigo, String descripcion, double precioUnitario, int cantidad, LocalDate fechaVencimiento) {
        super(codigo, descripcion, precioUnitario, cantidad);
        this.fechaVencimiento = fechaVencimiento;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }
}
