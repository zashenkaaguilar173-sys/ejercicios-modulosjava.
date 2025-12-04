package ejercicio6;

public class Empleado {

    private String clave;
    private double salarioMensual;
    private double retencion;

    public Empleado(String clave, double salarioMensual, double retencion) {
        this.clave = clave;
        this.salarioMensual = salarioMensual;
        this.retencion = retencion;
    }

    public double salarioNeto() {
        return salarioMensual - (salarioMensual * retencion / 100);
    }

    public void aumentarSalario(double porcentaje) {
        salarioMensual += salarioMensual * porcentaje / 100;
    }

    public String getClave() {
        return clave;
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    public double getRetencion() {
        return retencion;
    }

    public void setRetencion(double retencion) {
        this.retencion = retencion;
    }
}
