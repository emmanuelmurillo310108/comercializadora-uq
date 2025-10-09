package model;

public class ClienteFrecuente extends Cliente {

    private int puntosFidelidad;

    public ClienteFrecuente(int cedula, String nombre, String direccion, int puntosFidelidad) {
        super(cedula, nombre, direccion);
        this.puntosFidelidad = puntosFidelidad;
    }

    public int getPuntosFidelidad() {
        return puntosFidelidad;
    }

    public void setPuntosFidelidad(int puntosFidelidad) {
        this.puntosFidelidad = puntosFidelidad;
    }

    @Override
    public double calcularDescuento(double valor) {
        return valor * 0.05;
    }
}
