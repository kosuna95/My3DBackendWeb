package com.trg.tienda3d;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Inventario {
    private final List<Producto> productos = new ArrayList<Producto>();

    public void agregar(Producto p) {
        productos.add(p);
    }

    public boolean eliminar(int id) {
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getId() == id) {
                productos.remove(i);
                return true;
            }
        }
        return false;
    }

    public Producto buscarPorId(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public List<Producto> listar() {
        return new ArrayList<Producto>(productos);
    }

    public boolean estaVacio() {
        return productos.isEmpty();
    }

    public List<Producto> buscarPorNombre(String queryLower) {
        List<Producto> res = new ArrayList<Producto>();
        for (Producto p : productos) {
            if (p.getNombre().toLowerCase().contains(queryLower)) {
                res.add(p);
            }
        }
        return res;
    }
}
