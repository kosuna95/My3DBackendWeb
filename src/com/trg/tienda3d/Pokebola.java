package com.trg.tienda3d;

public class Pokebola extends Producto {
    private String colorPrincipal;
    private boolean incluyeBase;

    public Pokebola(String nombre, double precioArs, String colorPrincipal, boolean incluyeBase) {
        super(nombre, precioArs);
        this.colorPrincipal = colorPrincipal;
        this.incluyeBase = incluyeBase;
    }

    public String getColorPrincipal() {
        return colorPrincipal;
    }

    public void setColorPrincipal(String colorPrincipal) {
        this.colorPrincipal = colorPrincipal;
    }

    public boolean isIncluyeBase() {
        return incluyeBase;
    }

    public void setIncluyeBase(boolean incluyeBase) {
        this.incluyeBase = incluyeBase;
    }

    @Override
    public String getTipo() {
        return "Pokebola";
    }

    @Override
    public String toString() {
        return super.toDetalleMonedas() + String.format(" | Color: %s | Base: %s",
                colorPrincipal, incluyeBase ? "Sí" : "No");
    }
}
