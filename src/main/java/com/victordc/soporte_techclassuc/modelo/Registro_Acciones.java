/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.victordc.soporte_techclassuc.modelo;
import java.util.Stack;
/**
 *
 * @author luis gabriel
 */
public class Registro_Acciones {
     private Stack<Operacion> pilaOperaciones;

    public Registro_Acciones() {
        pilaOperaciones = new Stack<>();
    }

   

    public void registrarOperacion(String accion, Cliente cliente) {

        Operacion nueva = new Operacion(accion, cliente);

        pilaOperaciones.push(nueva);
    }



    public Operacion verUltimaOperacion() {

        if (pilaOperaciones.empty()) {
            return null;
        }

        return pilaOperaciones.peek();
    }

    

    public String deshacerUltimaOperacion(gestion_de_clientes cola,Historial_Atencion historial) {

        if (pilaOperaciones.empty()) {
            return "No hay operaciones para deshacer";
        }

        Operacion ultima = pilaOperaciones.pop();

        Cliente cliente = ultima.getCliente();

        switch (ultima.getTipoAccion().toLowerCase()) {

            case "agregar":

                cola.eliminarClienteCola(cliente.getID());

                return "Se deshizo agregar cliente: " + cliente.getNombre();

            case "eliminar":
              cola.agregarClienteColaInterno(cliente);  // 
              return "Se restauró cliente eliminado: " + cliente.getNombre();

           case "atender":
               historial.eliminarPorID(cliente.getID());
               cola.agregarClienteColaInterno(cliente);
               return "Se devolvió el cliente atendido a la cola";

            default:
                return "No se pudo deshacer la operación";
        }
    }

   

    public Stack<Operacion> getPilaOperaciones() {
        return pilaOperaciones;
    }

    public boolean estaVacia() {
        return pilaOperaciones.empty();
    }

    public int totalOperaciones() {
        return pilaOperaciones.size();
    }
}
