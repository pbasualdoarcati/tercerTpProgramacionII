public class Estudiantes {
    private String nombre;
    private String apellido;
    private String curso;
    private int calificacion;

    public Estudiantes(String nombre, String apellido, String curso, int calificacion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.curso = curso;
        this.calificacion = calificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCurso() {
        return curso;
    }

    public int getCalificacion() {
        return calificacion;
    }
    public void setCalificacion(int calificacion) {
        this.calificacion = calificacion;
    }

    /* Tarea: Instanciar a un estudiante, mostrar su información, aumentar y disminuir
calificaciones.
 */
    public void mostrarInformacion() {
        System.out.println("Nombre: " + getNombre());
        System.out.println("Apellido: " + getApellido());
        System.out.println("Curso: " + getCurso());
        System.out.println("Calificacion: " + getCalificacion());
    }
    public void aumentarCalificacion(int incremento) {
        setCalificacion(getCalificacion() + incremento);
    }

    public void disminuirCalificacion(int decremento) {
        setCalificacion(getCalificacion() - decremento);
    }
}

