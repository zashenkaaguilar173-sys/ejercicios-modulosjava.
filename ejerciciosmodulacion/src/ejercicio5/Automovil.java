package ejercicio5;

public class Automovil {

    private String marca;
    private int anioFabricacion;
    private int velocidadMaxima;

    public Automovil(String marca, int anioFabricacion, int velocidadMaxima) {
        this.marca = marca;
        this.anioFabricacion = anioFabricacion;
        this.velocidadMaxima = velocidadMaxima;
    }

    public String encender() {
        if (anioFabricacion >= 1990) {
            return "El vehículo encendió correctamente.";
        }
        return "El vehículo es demasiado antiguo para encender bien.";
    }

    public int calcularAntiguedad(int anioActual) {
        return anioActual - anioFabricacion;
    }

    public String getMarca() {
        return marca;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
}
