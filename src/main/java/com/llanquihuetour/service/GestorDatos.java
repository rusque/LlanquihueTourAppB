package com.llanquihuetour.service;

import com.llanquihuetour.model.Guia;
import com.llanquihuetour.model.Proveedor;
import com.llanquihuetour.model.Tour;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class GestorDatos {
    // COLECCIÓN DINÁMICA DE OBJETOS
    private ArrayList<Tour> listaTours;

    public GestorDatos() {
        this.listaTours = new ArrayList<>();
    }

    // MÉTODO PARA LEER EL ARCHIVO EXTERNO CSV
    public void cargarDesdeArchivo(String rutaArchivo) {
        String linea;
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            while ((linea = br.readLine()) != null) {
                // Separar los campos por coma
                String[] datos = linea.split(",");
                if (datos.length >= 9) {
                    String codigoTour = datos[0].trim();
                    String destinoTour = datos[1].trim();

                    // Extraer datos para construir el Guía (Composición)
                    String idGuia = datos[2].trim();
                    String nomGuia = datos[3].trim();
                    String espGuia = datos[4].trim();
                    Guia guia = new Guia(idGuia, nomGuia, espGuia);

                    // Extraer datos para construir el Proveedor (Composición)
                    String idProv = datos[5].trim();
                    String nomProv = datos[6].trim();
                    String tipoProv = datos[7].trim();
                    Proveedor proveedor = new Proveedor(idProv, nomProv, tipoProv);

                    double precio = Double.parseDouble(datos[8].trim());

                    // Instanciar el Tour con sus objetos compuestos y agregarlo al ArrayList
                    Tour tour = new Tour(codigoTour, destinoTour, guia, proveedor, precio);
                    listaTours.add(tour);
                }
            }
            System.out.println("[Sistema]: Se cargaron con éxito " + listaTours.size() + " tours desde el archivo.");
        } catch (IOException e) {
            System.out.println("[Error de Persistencia]: No se pudo leer el archivo. Detalle: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("[Error de Conversión]: El precio en el archivo tiene un formato inválido. " + e.getMessage());
        }
    }

    // OPERACIÓN AUTOMATIZADA: Recorrido Completo
    public void listarTodosLosTours() {
        if (listaTours.isEmpty()) {
            System.out.println("No hay tours registrados actualmente.");
            return;
        }
        for (Tour t : listaTours) {
            System.out.println(t);
        }
    }

    // OPERACIÓN AUTOMATIZADA: Búsqueda y Filtrado Eficiente
    public void buscarPorDestino(String criterioDestino) {
        System.out.println("\nBuscando coincidencias para el destino: \"" + criterioDestino + "\"...");
        boolean encontrado = false;
        for (Tour t : listaTours) {
            // Filtrado ignorando mayúsculas y minúsculas
            if (t.getDestino().toLowerCase().contains(criterioDestino.toLowerCase())) {
                System.out.println(t);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("❌ No se encontraron tours hacia el destino especificado.");
        }
    }
}