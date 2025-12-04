package ejercicio10;

public class CadenaTexto {

    private String cadena;
    private String id;
    private int longitudMaxima;

    public CadenaTexto(String cadena, String id, int longitudMaxima) {
        this.cadena = cadena;
        this.id = id;
        this.longitudMaxima = longitudMaxima;
    }

    public String agregarPrefijo(String prefijo) {
        return prefijo + cadena;
    }

    public int contarEspacios() {
        int contador = 0;
        for (char c : cadena.toCharArray()) {
            if (c == ' ') contador++;
        }
        return contador;
    }

    public String getCadena() {
        return cadena;
    }

    public String getId() {
        return id;
    }

    public int getLongitudMaxima() {
        return longitudMaxima;
    }

    public void setCadena(String cadena) {
        this.cadena = cadena;
    }
}
