package com.llanquihuetour.app;

import com.llanquihuetour.service.GestorDatos;

public class Main {
    public static void main(String[] args) {
        System.out.println("=================================================================");
        System.out.println("  SISTEMA DE GESTIÓN OPERATIVA - AGENCIA LLANQUIHUE TOUR (MAVEN) ");
        System.out.println("=================================================================\n");

        // Instanciar el motor del servicio
        GestorDatos gestor = new GestorDatos();

        String rutaCsv = "data/tours.csv";
        gestor.cargarDesdeArchivo(rutaCsv);

        // 2. RECORRIDO Y VISUALIZACIÓN COMPLETA POR CONSOLA
        System.out.println("\n>>>> IMPRESIÓN GENERAL DE TOURS COMPUESTOS EN MEMORIA <<<<");
        gestor.listarTodosLosTours();

        // 3. PRUEBAS AUTOMATIZADAS DE BÚSQUEDA Y FILTRADO (Búsquedas Simples)
        System.out.println("\n>>>> SIMULACIÓN DE CONSULTAS AUTOMATIZADAS <<<<");

        // Prueba 1: Destino que sí existe en los datos de prueba
        gestor.buscarPorDestino("Frutillar");

        // Prueba 2: Destino parcial que existe (Castro / Chiloé)
        gestor.buscarPorDestino("Castro");

        // Prueba 3: Destino inexistente para probar la robustez del filtro
        gestor.buscarPorDestino("Puerto Montt");

        System.out.println("\n=================================================================");
        System.out.println("     FIN DE LA VERIFICACIÓN DE DISTRIBUCIÓN - SEMANA 5           ");
        System.out.println("=================================================================");
    }
}