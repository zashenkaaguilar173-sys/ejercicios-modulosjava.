package ejercicio7;

public class Tarea {

    private String descripcion;
    private String prioridad;
    private boolean completada;

    public Tarea(String descripcion, String prioridad) {
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.completada = false;
    }

    public void completar() {
        completada = true;
    }

    public boolean esUrgente() {
        return prioridad.equalsIgnoreCase("Alta") && !completada;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }
}
