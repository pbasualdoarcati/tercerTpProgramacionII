public class Granja {
    private String idGallina;
    private int edad;
    private int cantidadHuevos;

    public Granja(String idGallina, int edad, int cantidadHuevos) {
        this.idGallina = idGallina;
        this.edad = edad;
        this.cantidadHuevos = cantidadHuevos;
    }
    public void ponerHuevo(int cantidad) {
        if (cantidad < 0 ){
            System.out.println("No se puede poner una cantidad negativa de huevos.");
            return;
        }
        this.cantidadHuevos += cantidad;
    }
    public void envejecer() {
        this.edad++;
    }
    public void mostrarInformacion() {
        System.out.println("ID de Gallina: " + idGallina);
        System.out.println("Edad: " + edad);
        System.out.println("Cantidad de Huevos: " + cantidadHuevos);
    }
    public int getEdad() {
        return edad;
    }

}
