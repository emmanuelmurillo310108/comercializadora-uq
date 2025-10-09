package model;

public class ProductoElectrodomestico extends Producto {

    private int garantia;

    public ProductoElectrodomestico(String codigo, String descripcion, double precioUnitario, int cantidad, int garantia) {
        super(codigo, descripcion, precioUnitario, cantidad);
        this.garantia = garantia;
    }

    public int getGarantia() {
        return garantia;
    }

    public void setGarantia(int garantia) {
        this.garantia = garantia;
    }
}
