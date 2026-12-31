package main.java.auditor.modelo;

import java.util.ArrayList;
import java.util.List;

public class Dispositivo {

    private String ip;
    private String nombre;
    private String tipo;
    private int puntaje = 100 ;
    private char nota = 'A';
    private List<Puerto> puertos;
    private List<Riesgo> riesgos;

    public Dispositivo(String ip, String nombre) {
        this.nombre = nombre;
        this.ip = ip;
    }

    public void agregarPuerto(Puerto p){
        this.puertos.add(p);
    }

    public void agregarRiesgo(Riesgo r){
        this.riesgos.add(r);
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public String getIp() {
        return ip;
    }

    public void setCalificacion(int puntaje, char nota){
        this.puntaje = puntaje;
        this.nota = nota;
    }

    public List<Puerto> getPuertos() {
        return new ArrayList<>(puertos);
    }

    public List<Riesgo> getRiesgos() {
        return new ArrayList<>(riesgos);
    }

    public int getUltimoOcteto(){
        String[] divisionOctetos =  ip.split("\\.");
        if (divisionOctetos.length != 4){
            throw new IllegalArgumentException("La direccion IP debe contener solo cuatro octetos");
        }
        int ultimoOcteto = Integer.parseInt(divisionOctetos[3]);
        return ultimoOcteto;
    }

    public static char notaPara(int puntaje){

        if (puntaje < 0 || puntaje > 100){
            throw new IllegalArgumentException("El puntaje solo puede ser de 0 a 100");
        }

        if (puntaje >= 90){
            return 'A';
        } else if (puntaje >= 75) {
            return 'B';
        } else if (puntaje >= 60) {
            return 'C';
        } else if (puntaje >= 40) {
            return 'D';
        }
        return 'F';
    }

    public String recomendacionGeneral(){
        if (nota == 'A'){
            return "Equipo bien protegido. Mantener las revisiones periódicas.";
        } else if (nota == 'B') {
            return "Riesgo bajo. Cerrar los servicios que no se usan";
        } else if (nota == 'C') {
            return "Riesgo moderado. Corregir pronto los riesgos altos y medios.";
        } else if (nota == 'D') {
            return "Riesgo alto. Cerrar los servicios inseguros lo antes posible.";
        } else if (nota == 'F') {
            return "Riesgo crítico. Aislar el equipo y corregir de inmediato los riesgos altos.";
        }
        throw new IllegalArgumentException("Las notas solo pueden ser [A, B, C, D, F]");
    }



}
