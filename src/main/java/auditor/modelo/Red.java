package main.java.auditor.modelo;
import java.time.*;

public class Red {

    private String nombre;
    private String cidr;
    private String descripcion;
    private LocalDate ultimaRevision;

    public Red(String nombre, String cidr, String descripcion) {
        this.nombre = nombre;
        this.cidr = cidr;
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCidr() {
        return cidr;
    }

    public void setCidr(String cidr) {
        this.cidr = cidr;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getUltimaRevision() {
        return ultimaRevision;
    }

    public void registrarRevision(){
        this.ultimaRevision = LocalDate.now();
    }

}
