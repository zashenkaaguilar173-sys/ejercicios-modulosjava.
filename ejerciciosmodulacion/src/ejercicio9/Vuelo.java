package ejercicio9;

public class Vuelo {

    private String codigo;
    private int capacidad;
    private int reservados;

    public Vuelo(String codigo, int capacidad, int reservados) {
        this.codigo = codigo;
        this.capacidad = capacidad;
        this.reservados = reservados;
    }

    public void reservarAsiento() {
        if (reservados < capacidad) {
            reservados++;
        } else {
            System.out.println("No hay asientos disponibles.");
        }
    }

    public double porcentajeOcupacion() {
        return (reservados * 100.0) / capacidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getReservados() {
        return reservados;
    }
}

