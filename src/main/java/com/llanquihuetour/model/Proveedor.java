package com.llanquihuetour.model;

public class Proveedor {
    private String id;
    private String nombre;
    private String tipoServicio;

    public Proveedor(String id, String nombre, String tipoServicio) {
        this.id = id;
        this.nombre = nombre;
        setTipoServicio(tipoServicio);
    }

    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTipoServicio() { return tipoServicio; }

    public void setTipoServicio(String tipoServicio) {
        // Validación obligatoria con try-catch según pauta
        try {
            if (tipoServicio == null || tipoServicio.trim().isEmpty()) {
                throw new IllegalArgumentException("El tipo de servicio no puede estar vacío.");
            }
            this.tipoServicio = tipoServicio;
        } catch (IllegalArgumentException e) {
            System.out.println("[Validación Proveedor]: " + e.getMessage());
            this.tipoServicio = "General";
        }
    }

    @Override
    public String toString() {
        return "Proveedor [ID=" + id + ", Nombre=" + nombre + ", Servicio=" + tipoServicio + "]";
    }
}