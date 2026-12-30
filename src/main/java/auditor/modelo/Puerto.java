package main.java.auditor.modelo;

public class Puerto {
    private int numero;
    private String servicio;

    public Puerto(int numero) {
        this.numero = numero;
        this.servicio = "Sin identificar";
    }

    public int getNumero() {
        return numero;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

}
