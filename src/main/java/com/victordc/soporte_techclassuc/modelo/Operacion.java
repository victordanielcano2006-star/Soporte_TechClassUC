/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.victordc.soporte_techclassuc.modelo;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
/**
 *
 * @author luis gabriel
 */
public class Operacion {
    private String tipoAccion;
    private Cliente cliente;
    private LocalDateTime fechaHora;

    public Operacion(String tipoAccion, Cliente cliente) {
        this.tipoAccion = tipoAccion;
        this.cliente = cliente;
        this.fechaHora = LocalDateTime.now();
    }

    public String getTipoAccion() {
        return tipoAccion;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    @Override
    public String toString() {

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        return "[" + fechaHora.format(formato) + "] "
                + tipoAccion.toUpperCase()
                + " -> "
                + cliente.toString();
    }
}
