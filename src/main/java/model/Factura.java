package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Factura {

    private int codigo;
    private LocalDate fecha;
    private double total;
    private Cliente cliente;
    private Empresa ownedByEmpresa;
    private ArrayList<DetalleFactura> listaDetalleFactura;

}
