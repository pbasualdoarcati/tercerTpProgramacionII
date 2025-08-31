public class App {
    public static void main(String[] args) throws Exception {

        Estudiantes estudiante1 = new Estudiantes("Juan", "Pérez", "Matemáticas", 8);
        Mascotas mascota1 = new Mascotas("Firulais", "Perro", 3);
        Libro libro1 = new Libro("Cien Años de Soledad", "Gabriel García Márquez", 1967);
        Granja gallina1 = new Granja("a1asd-14asa-141s-aa412", 2, 0);
        Granja gallina2 = new Granja("b2bsd-24bsb-242s-bb523", 1, 0);
        NaveEspacial nave1 = new NaveEspacial("Nave1", 50);

        estudiante1.mostrarInformacion();
        estudiante1.aumentarCalificacion(2);
        System.out.println("La nueva calificación es: " + estudiante1.getCalificacion());
        estudiante1.disminuirCalificacion(1);
        System.out.println("La nueva calificación es: " + estudiante1.getCalificacion());
        System.out.println("---------------------------------------");
        mascota1.mostrarInformacion();
        mascota1.cumplirAnios();
        System.out.println("Tu mascota se llama: " + mascota1.getNombre());
        System.out.println("La especie es: " + mascota1.getEspecie());
        System.out.println("La edad es: " + mascota1.getEdad());
        mascota1.cumplirAnios();
        mascota1.cumplirAnios();
        System.out.println("---------------------------------------");
        libro1.mostrarInformacion();
        libro1.setAnioPublicacion(1970);
        System.out.println("Año de publicación actualizado: " + libro1.getAnioPublicacion());
        System.out.println("Cambiaremos el año de publicación a -5: ");
        libro1.setAnioPublicacion(-5); // Prueba de año inválido
        System.out.println("Mostramos información final del libro");
        libro1.mostrarInformacion();
        System.out.println("---------------------------------------");
        gallina1.mostrarInformacion();
        gallina1.ponerHuevo(5);
        gallina1.mostrarInformacion();
        System.out.println("Gallina cumple años:");
        gallina1.envejecer();
        System.out.println("Nueva edad: " + gallina1.getEdad());
        System.out.println("---------------------------------------");
        gallina1.mostrarInformacion();
        gallina2.mostrarInformacion();
        gallina2.ponerHuevo(3);
        gallina2.mostrarInformacion();
        System.out.println("Gallina cumple años: ");
        gallina2.envejecer();
        System.out.println("Nueva edad: " + gallina2.getEdad());
        System.out.println("---------------------------------------");
        gallina2.mostrarInformacion();

        System.out.println("---------------------------------------");
        nave1.despegar();
        nave1.avanzar();
        nave1.recargarCombustible(30);
        nave1.avanzar();
        nave1.mostrarEstado();
    }
}
