/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.victordc.soporte_techclassuc.modelo;

/**
 *
 * @author Victor Daniel
 */
public class Cliente{
    private int ID;
    private String Nombre;
    private String TipoSolicitud;
    private String Prioridad;
    private int tiempoAtencion;


    public Cliente(int ID, String Nombre, String TipoSolicitud, String Prioridad) {
        this.ID = ID;
        this.Nombre = Nombre;
        this.TipoSolicitud = TipoSolicitud;
        this.Prioridad = Prioridad;
        this.tiempoAtencion = 0;
    }

    public int getID() {
        return ID;
    }
 
    public String getNombre() {
        return Nombre;
    }
 
    public String getTipoSolicitud() {
        return TipoSolicitud;
    }
 
    public String getPrioridad() {
        return Prioridad;
    }
 
    public int getTiempoAtencion() {
        return tiempoAtencion;
    }
 
    public void setTiempoAtencion(int tiempoAtencion) {
        this.tiempoAtencion = tiempoAtencion;
    }
 
    @Override
    public String toString() {
        return "ID: " + ID + " | " + Nombre + " | " + TipoSolicitud + " | " + Prioridad;
    }
}
