package main.java.auditor.modelo;

public class Riesgo {

    private int puerto;
    private String gravedad;
    private String descripcion;
    private String recomendacion;

    public Riesgo(int puerto, String gravedad, String descripcion, String recomendacion) {
        this.puerto = puerto;
        this.gravedad = gravedad;
        this.descripcion = descripcion;
        this.recomendacion = recomendacion;
    }

    public int getPuerto() {
        return puerto;
    }

    public String getGravedad() {
        return gravedad;
    }

    public String getRecomendacion() {
        return recomendacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getPenalizacion(){
        if (this.gravedad.equals("Alta")){
                return 25;
        }
        if (this.gravedad.equals("Media")) {
            return 10;
        }
        if (this.gravedad.equals("Baja")){
            return 5;
        }
        throw new IllegalArgumentException("El nivel de gravedad debe de ser Alta, Media, Baja");
    }
}
