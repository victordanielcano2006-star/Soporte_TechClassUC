/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.victordc.soporte_techclassuc.modelo;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 *
 * @author Victor Daniel
 */
public class gestion_de_clientes {
    private Queue<Cliente> cola;
    private Cliente clienteActual;
    
    
    public gestion_de_clientes(){
        this.cola = new ArrayDeque<>();
        this.clienteActual = null;
    }
    
    
    public void agregarClienteCola(Cliente nuevo){
        cola.add(nuevo);
        javax.swing.JOptionPane.showMessageDialog(null, "Registro exitoso");
        
    }
    
    public void clienteSiendoAtentido(){
        if(cola.isEmpty()){
            javax.swing.JOptionPane.showMessageDialog(null, "No hay clientes en la cola");
            clienteActual = null;
            return;
        }
        clienteActual = cola.poll();
        javax.swing.JOptionPane.showMessageDialog(null, "El cliente va a ser atendido");
        
    }
    
    public boolean eliminarClienteCola(int id){
        Cliente encontrado = null;
        
        for(Cliente a : cola){
            if(a.getID() == id){
                encontrado = a;
                break;
            }
        }
        
        if(encontrado != null){
            cola.remove(encontrado);
            return true;
        }
        else{
            javax.swing.JOptionPane.showMessageDialog(null, "El cliente con el id ingresado no ha sido encontrado");
            return false;
        }
    }
    
    
    public Queue<Cliente> getCola(){
        return cola;
    }
    
    public Cliente getClienteActual(){
        return clienteActual;
    }
    
    public int clientesEnEspera(){
        return cola.size();
    }
    public void agregarClienteColaInterno(Cliente cliente) {
    cola.add(cliente);
}
   
}
