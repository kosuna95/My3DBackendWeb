package com.trg.tienda3d;

import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final Inventario inventario = new Inventario();

    public static void main(String[] args) {
        // Datos de ejemplo (seed)
        inventario.agregar(new Figura3D("Figura Pikachu", 18500.0, "PLA", 12.5));
        inventario.agregar(new Pokebola("Pokebola Clásica", 9900.0, "Rojo/Blanco", true));
        inventario.agregar(new ArticuloVariado("Soporte Display 3D", 7200.0, "Accesorio"));

        // Menú principal
        while (true) {
            System.out.println();
            System.out.println("=== Tienda 3D ===  (TC: " + String.format("%.2f", CurrencyConverter.getExchangeRateArsPerUsd()) + " ARS/USD)");
            System.out.println("[1] Listar productos");
            System.out.println("[2] Agregar producto");
            System.out.println("[3] Editar precio ARS");
            System.out.println("[4] Eliminar producto");
            System.out.println("[5] Buscar por nombre");
            System.out.println("[6] Cambiar tipo de cambio (ARS por USD)");
            System.out.println("[0] Salir");
            System.out.print("Elija una opción: ");
            int op = Utils.leerEntero(sc);

            switch (op) {
                case 1:
                    listar();
                    break;
                case 2:
                    agregar();
                    break;
                case 3:
                    editarPrecio();
                    break;
                case 4:
                    eliminar();
                    break;
                case 5:
                    buscar();
                    break;
                case 6:
                    cambiarTC();
                    break;
                case 0:
                    System.out.println("¡Hasta luego!");
                    return;
                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        }
    }

    private static void listar() {
        if (inventario.estaVacio()) {
            System.out.println("No hay productos aún.");
            return;
        }
        System.out.println("-- LISTA DE PRODUCTOS --");
        for (Producto p : inventario.listar()) {
            System.out.println(p.toDetalleMonedas());
        }
    }

    private static void agregar() {
        System.out.println("Tipo de producto:");
        System.out.println("[1] Figura 3D");
        System.out.println("[2] Pokebola");
        System.out.println("[3] Artículo Variado");
        System.out.print("Elija: ");
        int tipo = Utils.leerEntero(sc);
        sc.nextLine(); // limpiar

        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();

        System.out.print("Precio (ARS): ");
        double precioArs = Utils.leerDouble(sc);

        switch (tipo) {
            case 1:
                System.out.print("Material (ej: PLA/ABS/Resina): ");
                String material = sc.nextLine().trim();
                System.out.print("Altura (cm): ");
                double altura = Utils.leerDouble(sc);
                inventario.agregar(new Figura3D(nombre, precioArs, material, altura));
                break;
            case 2:
                System.out.print("Color principal: ");
                String color = sc.nextLine().trim();
                System.out.print("¿Incluye base? (true/false): ");
                boolean base = Utils.leerBoolean(sc);
                inventario.agregar(new Pokebola(nombre, precioArs, color, base));
                break;
            case 3:
                System.out.print("Categoría (ej: Accesorio/Decoración): ");
                String categoria = sc.nextLine().trim();
                inventario.agregar(new ArticuloVariado(nombre, precioArs, categoria));
                break;
            default:
                System.out.println("Tipo inválido.");
                break;
        }
    }

    private static void editarPrecio() {
        System.out.print("ID del producto a editar: ");
        int id = Utils.leerEntero(sc);
        Producto p = inventario.buscarPorId(id);
        if (p == null) {
            System.out.println("No existe un producto con ID " + id);
            return;
        }
        System.out.println("Actual: " + p.toDetalleMonedas());
        System.out.print("Nuevo precio ARS: ");
        double nuevo = Utils.leerDouble(sc);
        p.setPrecioArs(nuevo);
        System.out.println("Actualizado: " + p.toDetalleMonedas());
    }

    private static void eliminar() {
        System.out.print("ID del producto a eliminar: ");
        int id = Utils.leerEntero(sc);
        boolean ok = inventario.eliminar(id);
        System.out.println(ok ? "Eliminado." : "No se encontró el producto.");
    }

    private static void buscar() {
        System.out.print("Texto a buscar en el nombre: ");
        sc.nextLine(); // limpiar
        String q = sc.nextLine().trim().toLowerCase();
        java.util.List<Producto> lista = inventario.buscarPorNombre(q);
        if (lista.isEmpty()) {
            System.out.println("Sin resultados.");
        } else {
            for (Producto p : lista) {
                System.out.println(p.toDetalleMonedas());
            }
        }
    }

    private static void cambiarTC() {
        System.out.print("Nuevo TC (ARS por USD): ");
        double tc = Utils.leerDouble(sc);
        if (tc > 0) {
            CurrencyConverter.setExchangeRateArsPerUsd(tc);
            System.out.println("Tipo de cambio actualizado.");
        } else {
            System.out.println("Valor inválido.");
        }
    }
}
