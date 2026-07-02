
package concesionario;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
       // Lista de Vehículos
        ArrayList<Vehiculo> inventario = new ArrayList<>();

        // Agregar vehículos
        inventario.add(new Automovil("Toyota", "Corolla", 80000000, 5));
        inventario.add(new Automovil("Mazda", "3", 90000000, 4));
        inventario.add(new Moto("Yamaha", "FZ", 12000000, 250));
        inventario.add(new Moto("Kawasaki", "Ninja", 40000000, 650));

        // Mostrar todos los vehículos
        double totalInventario = 0;
        System.out.println("=== Inventario del Concesionario ===\n");
        for (Vehiculo v : inventario) {
            System.out.println(v);
            totalInventario += v.precioFinal();
        }

        System.out.printf("\nTotal del inventario: $%,.2f\n", totalInventario);
    }
}
 
