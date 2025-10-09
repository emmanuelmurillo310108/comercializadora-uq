package model;

import java.util.ArrayList;

public class Producto {
    private String codigo;
    private String descripcion;
    private double precioUnitario;
    private int cantidad;
    private ArrayList<DetalleFactura> listaDetalleFactura;

    public Producto(String codigo, String descripcion, double precioUnitario, int cantidad, ArrayList<DetalleFactura> listaDetalleFactura) {
        if(codigo.isBlank() || descripcion.isBlank() ||  precioUnitario <= 0) {
            throw new IllegalArgumentException("Datos ivalidos.");
        }
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;
        this.listaDetalleFactura = listaDetalleFactura;
    }


    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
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
