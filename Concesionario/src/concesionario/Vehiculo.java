
package concesionario;

public abstract class Vehiculo {
    // Atributos privados (encapsulamiento)
    private String marca;
    private String modelo;
    private double precioBase;

    // Constructor con validación
    public Vehiculo(String marca, String modelo, double precioBase) {
        if (precioBase <= 0) {
            throw new IllegalArgumentException("El precio base debe ser mayor que 0.");
        }
        this.marca = marca;
        this.modelo = modelo;
        this.precioBase = precioBase;
    }

    // Getters públicos
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    // Método abstract
    protected abstract double impuesto();

    // Método común
    public double precioFinal() {
        return precioBase + impuesto();
    }


    // Método ficha
    public String ficha() {
        return String.format("Marca: %s, Modelo: %s, Precio base: $%,.2f", marca, modelo, precioBase);
}

    // toString para impresión legible
    @Override
    public String toString() {
        return ficha() + String.format(" | Precio final: $%,.2f", precioFinal());
    }
}

