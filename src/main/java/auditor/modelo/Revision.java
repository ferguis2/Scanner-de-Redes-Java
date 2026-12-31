package main.java.auditor.modelo;

import java.time.*;
import java.util.*;

public class Revision {

    public static final int TOTAL_DIRECCIONES = 254;
    private LocalDateTime fechaHora;
    private long duracionSegundos;
    private int direccionesRevisadas;
    private String estado = "En curso";
    private Red red;
    private List<Dispositivo> dispositivos;

    public Revision(Red red) {
        this.red = red;
        this.fechaHora = LocalDateTime.now();
    }

    public synchronized void agregarDispositivo (Dispositivo d){
        this.dispositivos.add(d);
    }

    public synchronized void avanzar(){
        this.direccionesRevisadas +=1;
    }

    public synchronized String getProgreso(){
        return String.format("%-3d/254 - %-6s", this.direccionesRevisadas, this.estado);
    }

    public synchronized void finalizar(){
        this.estado = "Finalizado";
        Duration tiempo = Duration.between(fechaHora, LocalDateTime.now());
        duracionSegundos = tiempo.getSeconds();
        dispositivos.sort(Comparator.comparingInt(Dispositivo::getUltimoOcteto));
    }

    public synchronized char getNotaPromedio(){

        if (dispositivos.isEmpty()){
            return '-';
        }

        int promedio = 0;
        for (Dispositivo d: dispositivos){
            promedio+=d.getPuntaje();
        }
        promedio = promedio/dispositivos.size();
        return Dispositivo.notaPara(promedio);
    }

    public synchronized Dispositivo buscarDispositivo(String ip){
        for (Dispositivo d: dispositivos){
            if (d.getIp().equals(ip)){
                return d;
            }
        }
        return null;
    }

    public synchronized List<Dispositivo> getDispositivos() {
        return dispositivos;
    }

    public synchronized int getDireccionesRevisadas() {
        return direccionesRevisadas;
    }

    public synchronized String getEstado() {
        return estado;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public long getDuracionSegundos() {
        return duracionSegundos;
    }

    public Red getRed() {
        return red;
    }
}
