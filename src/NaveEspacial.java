public class NaveEspacial {
    private String nombre;
    private int combustible;

    public NaveEspacial(String nombre, int combustible) {
        this.nombre = nombre;
        this.combustible = combustible;
    }
    public void despegar() {
        if (combustible > 0) {
            System.out.println("La nave " + nombre + " ha despegado.");
            combustible--;
        } else {
            System.out.println("No hay suficiente combustible para despegar.");
        }
    }
    public void avanzar() {
        if (combustible > 50) {
            System.out.println("La nave " + nombre + " está avanzando.");
            combustible--;
        } else {
            System.out.println("No hay suficiente combustible para avanzar.");
        }
    }
    public int recargarCombustible(int cantidad) {
        if (cantidad > 0) {
            combustible += cantidad;
            System.out.println("La nave " + nombre + " ha sido recargada con " + cantidad + " unidades de combustible.");
        } else {
            System.out.println("Cantidad de combustible inválida.");
        }
        return combustible;
    }
    public void mostrarEstado() {
        System.out.println("Estado de la nave " + nombre + ":");
        System.out.println("Combustible restante: " + combustible);
    }

}
