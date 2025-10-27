package com.trg.tienda3d;

public abstract class Producto {
    private static int nextId = 1;
    private final int id;
    private String nombre;
    private double precioArs; // precio base en ARS

    public Producto(String nombre, double precioArs) {
        this.id = nextId++;
        this.nombre = nombre;
        this.precioArs = precioArs;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioArs() {
        return precioArs;
    }

    public void setPrecioArs(double precioArs) {
        this.precioArs = precioArs;
    }

    public double getPrecioUsd() {
        return CurrencyConverter.arsToUsd(precioArs);
    }

    public abstract String getTipo();

    public String toDetalleMonedas() {
        return String.format("#%d [%s] %s | ARS $%.2f | USD $%.2f",
                id, getTipo(), nombre, precioArs, getPrecioUsd());
    }

    @Override
    public String toString() {
        return toDetalleMonedas();
    }
}
