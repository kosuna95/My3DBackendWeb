package com.trg.tienda3d;

public class Figura3D extends Producto {
    private String material;
    private double alturaCm;

    public Figura3D(String nombre, double precioArs, String material, double alturaCm) {
        super(nombre, precioArs);
        this.material = material;
        this.alturaCm = alturaCm;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public double getAlturaCm() {
        return alturaCm;
    }

    public void setAlturaCm(double alturaCm) {
        this.alturaCm = alturaCm;
    }

    @Override
    public String getTipo() {
        return "Figura3D";
    }

    @Override
    public String toString() {
        return super.toDetalleMonedas() + String.format(" | Material: %s | Altura: %.1fcm", material, alturaCm);
    }
}
