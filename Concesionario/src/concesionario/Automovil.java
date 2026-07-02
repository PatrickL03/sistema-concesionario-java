
package concesionario;

public class Automovil extends Vehiculo {
    private int puertas;

    public Automovil(String marca, String modelo, double precioBase, int puertas) {
        super(marca, modelo, precioBase);
        if (puertas <= 0) {
            throw new IllegalArgumentException("El número de puertas debe ser mayor que 0.");
        }
        this.puertas = puertas;
    }

    public int getPuertas() {
        return puertas;
    }

    // Implementación del impuesto (herencia + polimorfismo)
    @Override
    protected double impuesto() {
        double impuesto = getPrecioBase() * 0.08; // 8%
        if (puertas == 5) {
            impuesto -= getPrecioBase() * 0.01; // Descuento del 1%
        }
        return impuesto;
    }

    @Override
    public String ficha() {
        return super.ficha() + ", Puertas: " + puertas;
    }
}
