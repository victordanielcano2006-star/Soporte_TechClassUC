/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.victordc.soporte_techclassuc.modelo;
import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;
/**
 *
 * @author Lian
 */
public class Historial_Atencion {
    
    // LinkedList como estructura de Lista (requerimiento del proyecto)
    private LinkedList<Cliente> historial;
 
    public Historial_Atencion() {
        this.historial = new LinkedList<>();
    }
 
    /**
     * Agrega un cliente al final del historial una vez fue atendido.
     *
     * @param cliente Cliente que terminó de ser atendido.
     */
    public void agregarAtendido(Cliente cliente) {
        historial.addLast(cliente);
    }
 
    /**
     * Busca un cliente en el historial por su ID.
     *
     * @param id ID del cliente a buscar.
     * @return El cliente encontrado, o null si no existe.
     */
    public Cliente buscarPorID(int id) {
        for (Cliente c : historial) {
            if (c.getID() == id) {
                return c;
            }
        }
        return null;
    }
 
    /**
     * Retorna una lista de clientes filtrados por tipo de solicitud.
     *
     * @param tipo "Soporte", "Mantenimiento" o "Reclamo"
     * @return Lista de clientes que coinciden con el tipo.
     */
    public List<Cliente> buscarPorTipo(String tipo) {
        List<Cliente> resultado = new ArrayList<>();
        for (Cliente c : historial) {
            if (c.getTipoSolicitud().equalsIgnoreCase(tipo)) {
                resultado.add(c);
            }
        }
        return resultado;
    }
 
    /**
     * Elimina un cliente del historial por ID.
     * Usado por el módulo de Pila (undo de "atender").
     *
     * @param id ID del cliente a retirar.
     * @return El cliente eliminado, o null si no se encontró.
     */
    public Cliente eliminarPorID(int id) {
        Cliente encontrado = null;
        for (Cliente c : historial) {
            if (c.getID() == id) {
                encontrado = c;
                break;
            }
        }
        if (encontrado != null) {
            historial.remove(encontrado);
        }
        return encontrado;
    }
 
    /**
     * Retorna la LinkedList completa del historial.
     *
     * @return LinkedList<Cliente> con todos los atendidos.
     */
    public LinkedList<Cliente> getHistorial() {
        return historial;
    }
 
    /**
     * Retorna el total de clientes atendidos.
     *
     * @return Tamaño de la lista.
     */
    public int getTotalAtendidos() {
        return historial.size();
    }
 
    /**
     * Calcula el promedio del tiempo de atención de todos los clientes.
     * Si no hay atendidos, retorna 0.
     *
     * @return Promedio en minutos (según tiempoAtencion del Cliente).
     */
    public double getPromedioTiempoAtencion() {
        if (historial.isEmpty()) {
            return 0;
        }
        int total = 0;
        for (Cliente c : historial) {
            total += c.getTiempoAtencion();
        }
        return (double) total / historial.size();
    }
}
