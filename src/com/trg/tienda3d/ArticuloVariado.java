package com.trg.tienda3d;

public class ArticuloVariado extends Producto {
    private String categoria;

    public ArticuloVariado(String nombre, double precioArs, String categoria) {
        super(nombre, precioArs);
        this.categoria = categoria;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String getTipo() {
        return "Artículo";
    }

    @Override
    public String toString() {
        return super.toDetalleMonedas() + String.format(" | Categoría: %s", categoria);
    }
}
