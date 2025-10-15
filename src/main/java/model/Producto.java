package model;

import java.util.ArrayList;

public abstract class Producto {
    protected String codigo;
    protected String nombre;
    protected double precioUnitario;
    protected int cantidad;
    protected ArrayList<DetalleFactura> listaDetalleFactura;

    public Producto(String codigo, String nombre, double precioUnitario, int cantidad, ArrayList<DetalleFactura> listaDetalleFactura) {
        if (codigo == null || codigo.isBlank())
            throw new IllegalArgumentException("El codigo no puede estar vacio");
        if (nombre == null || nombre.isBlank())
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        if (precioUnitario <= 0)
            throw new IllegalArgumentException("El precio unitario debe ser mayor que 0");
        if (cantidad < 0)
            throw new IllegalArgumentException("La cantidad no puede ser negativa");

        this.codigo = codigo;
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;
        this.listaDetalleFactura = new ArrayList<>();
    }


    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getCantidad() { return cantidad; }

    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public ArrayList<DetalleFactura> getListaDetalleFactura() {
        return listaDetalleFactura;
    }

    public void setListaDetalleFactura(ArrayList<DetalleFactura> listaDetalleFactura) {
        this.listaDetalleFactura = listaDetalleFactura;
    }
}
