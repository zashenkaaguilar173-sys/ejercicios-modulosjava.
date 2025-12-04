package ejercicio1;

public class Libro {
    private String id;
    private String autor;
    private boolean prestado;

    public Libro(String id, String autor) {
        this.id = id;
        this.autor = autor;
        this.prestado = false;
    }

    public void reservar() {
        if (!prestado) {
            prestado = true;
            System.out.println("Libro reservado.");
        } else {
            System.out.println("El libro ya está prestado.");
        }
    }

    public boolean esApto(int antiguedad) {
        return antiguedad > 5;
    }

    public String getId() {
        return id;
    }

    public String getAutor() {
        return autor;
    }

    public boolean isPrestado() {
        return prestado;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setPrestado(boolean prestado) {
        this.prestado = prestado;
    }
}
