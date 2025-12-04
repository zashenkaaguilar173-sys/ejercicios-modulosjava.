package ejercicio2;


public class Producto {

    private String referencia;
    private int cantidad;
    private double precioUnitario;

    public Producto(String referencia, int cantidad, double precioUnitario) {
        this.referencia = referencia;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public void agregarStock(int entrada) {
        cantidad += entrada;
    }

    public double valorTotal() {
        return cantidad * precioUnitario;
    }

    public String getReferencia() {
        return referencia;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
}
