/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.victordc.soporte_techclassuc.APP;

import com.victordc.soporte_techclassuc.controlador.Gestion_de_Clientes_Controlador;
import com.victordc.soporte_techclassuc.controlador.Historial_Atencion_Controlador;
import com.victordc.soporte_techclassuc.modelo.Historial_Atencion;
import com.victordc.soporte_techclassuc.modelo.gestion_de_clientes;
import com.victordc.soporte_techclassuc.vista.Vista_Gestion_de_Clientes;

/**
 *
 * @author Victor Daniel
 */
public class Soporte_TechClassUC {

    public static void main(String[] args) {
      //  Modelos compartidos
        gestion_de_clientes modeloCola        = new gestion_de_clientes();
        Historial_Atencion  modeloHistorial   = new Historial_Atencion();
        
 
        // Vistas
        Vista_Gestion_de_Clientes  vistaClientes  = new Vista_Gestion_de_Clientes();
       
 
        // Controladores (reciben modelos compartidos)
        Historial_Atencion_Controlador ctrlHistorial = new Historial_Atencion_Controlador(vistaClientes, modeloHistorial);
        Gestion_de_Clientes_Controlador ctrlClientes = new Gestion_de_Clientes_Controlador(vistaClientes, modeloCola, modeloHistorial, ctrlHistorial);
 
        
 
        // iniciar() del historial conecta los botones despues de que
        // el controlador de clientes ya registró sus propios listeners
        ctrlHistorial.iniciar();
 
        // Mostrar la ventana principal
        ctrlClientes.iniciar();
    }
}
