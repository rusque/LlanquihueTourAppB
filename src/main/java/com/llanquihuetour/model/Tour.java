package com.llanquihuetour.model;

public class Tour {
    private String codigo;
    private String destino;
    private double precio;

    // COMPOSICIÓN: Relación estructural fuerte entre clases
    private Guia guia;
    private Proveedor proveedor;

    public Tour(String codigo, String destino, Guia guia, Proveedor proveedor, double precio) {
        this.codigo = codigo;
        this.destino = destino;
        this.guia = guia;
        this.proveedor = proveedor;
        setPrecio(precio);
    }

    // Getters y Setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }

    public Guia getGuia() { return guia; }
    public void setGuia(Guia guia) { this.guia = guia; }

    public Proveedor getProveedor() { return proveedor; }
    public void setProveedor(Proveedor proveedor) { this.proveedor = proveedor; }

    public double getPrecio() { return precio; }

    public void setPrecio(double precio) {
        // Validación obligatoria con try-catch según pauta
        try {
            if (precio < 0) {
                throw new IllegalArgumentException("El precio de un tour no puede ser negativo.");
            }
            this.precio = precio;
        } catch (IllegalArgumentException e) {
            System.out.println("[Validación Tour " + codigo + "]: " + e.getMessage() + " Asignando $0.");
            this.precio = 0;
        }
    }

    @Override
    public String toString() {
        return "==================================================\n" +
                " TOUR CÓDIGO: " + codigo + " | DESTINO: " + destino + "\n" +
                " PRECIO ASOCIADO: $" + precio + "\n" +
                "   -> " + guia + "\n" +
                "   -> " + proveedor + "\n" +
                "==================================================";
    }
}