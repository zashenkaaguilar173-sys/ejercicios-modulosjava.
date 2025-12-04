package ejercicio8;

public class Temperatura {

    private double valor;
    private String unidad;
    private String fecha;

    public Temperatura(double valor, String unidad, String fecha) {
        this.valor = valor;
        this.unidad = unidad;
        this.fecha = fecha;
    }

    public void convertir() {
        if (unidad.equalsIgnoreCase("C")) {
            valor = (valor * 9/5) + 32;
            unidad = "F";
        } else {
            valor = (valor - 32) * 5/9;
            unidad = "C";
        }
    }

    public boolean esExtrema() {
        if (unidad.equalsIgnoreCase("C")) {
            return valor > 40;
        }
        double celsius = (valor - 32) * 5/9;
        return celsius > 40;
    }

    public double getValor() {
        return valor;
    }

    public String getUnidad() {
        return unidad;
    }

    public String getFecha() {
        return fecha;
    }
}
