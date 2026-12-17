/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.victordc.soporte_techclassuc.controlador;
import com.victordc.soporte_techclassuc.modelo.Registro_Acciones;
import com.victordc.soporte_techclassuc.vista.Vista_Gestion_de_Clientes;


/**
 *
 * @author luis gabriel
 */
public class Registro_Operaciones_Controlador {
    
    private Vista_Gestion_de_Clientes vista1;

    private Registro_Acciones modelo;

    public Registro_Operaciones_Controlador(Vista_Gestion_de_Clientes vista,Registro_Acciones modelo) {

        this.vista1 = vista;

        this.modelo = modelo;
    }

    public void mostrarOperaciones() {

        StringBuilder sb = new StringBuilder();

        for (int i = modelo.getPilaOperaciones().size() - 1;
                i >= 0;
                i--) {

            sb.append(
                    modelo.getPilaOperaciones().get(i)
            ).append("\n\n");
        }

        vista1.getTxtAreaOperaciones().setText(sb.toString());
    }

    public void iniciar() {

        mostrarOperaciones();
    }

}
