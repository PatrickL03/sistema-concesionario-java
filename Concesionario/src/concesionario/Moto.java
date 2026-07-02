
package concesionario;

public class Moto extends Vehiculo {
    private int cc;

    public Moto(String marca, String modelo, double precioBase, int cc) {
        super(marca, modelo, precioBase);
        if (cc <= 0) {
            throw new IllegalArgumentException("El cilindraje debe ser mayor que 0.");
        }
        this.cc = cc;
    }

    public int getCc() {
        return cc;
    }

    @Override
    protected double impuesto() {
        if (cc <= 250) {
            return getPrecioBase() * 0.05; // 5%
        } else {
            return getPrecioBase() * 0.09; // 9%
        }
    }

    @Override
    public String ficha() {
        return super.ficha() + ", Cilindraje: " + cc + "cc";
    }
}
