/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.victordc.soporte_techclassuc.controlador;
import com.victordc.soporte_techclassuc.modelo.Cliente;
import com.victordc.soporte_techclassuc.modelo.Historial_Atencion;
import com.victordc.soporte_techclassuc.modelo.gestion_de_clientes;
import com.victordc.soporte_techclassuc.vista.Vista_Gestion_de_Clientes;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.victordc.soporte_techclassuc.modelo.Registro_Acciones;
import com.victordc.soporte_techclassuc.controlador.Registro_Operaciones_Controlador;
import java.time.Instant;

/**
 *
 * @author Victor Daniel
 */
public class Gestion_de_Clientes_Controlador implements ActionListener{
    
private Vista_Gestion_de_Clientes vista1;
private gestion_de_clientes modelo1;
private Historial_Atencion modeloHistorial;
private Registro_Acciones registro;
private Historial_Atencion_Controlador historial;
private Instant inicioAtencion = null;

 public Gestion_de_Clientes_Controlador(Vista_Gestion_de_Clientes jframe1,gestion_de_clientes model1,Historial_Atencion historialModelo,Historial_Atencion_Controlador ctrlH) {
        this.vista1        = jframe1;
        this.modelo1       = model1;
        this.modeloHistorial = historialModelo;
        this.registro      = new Registro_Acciones();
        this.historial     = ctrlH;
 
        this.vista1.getBtnRegistrar().addActionListener(e -> {registrarCliente();limpiarCamposRegistarCliente();});
        this.vista1.getBtnAtender().addActionListener(e -> atenderSiguiente());
        this.vista1.getBtnFinalizarAtencion().addActionListener(e -> finalizarAtencionActual());
        this.vista1.getBtnEliminarCliente().addActionListener(e -> eliminarCliente());
        this.vista1.getBtnDeshacer().addActionListener(e -> deshacerUltimaOperacion());
        this.vista1.getBtnVerOperaciones().addActionListener(e -> abrirRegistroOperaciones());
 
        limpiarTablaRegistro();
        limpiarTablaAtencion();
        
        // Finalizar deshabilitado hasta que haya un cliente siendo atendido
        vista1.getBtnFinalizarAtencion().setEnabled(false);
    }
 
    //metodos 
 
    public void registrarCliente() {
        try {
            if (vista1.getComboxSolicitud().getSelectedIndex() == 0 ||
                vista1.getComboxPrioridad().getSelectedIndex() == 0 ||
                vista1.getTxtNombre().getText().trim().isEmpty()) {
                throw new NumberFormatException();
            }
 
            int id = Integer.parseInt(vista1.getTxtID().getText());
            String nombre = vista1.getTxtNombre().getText().trim();
            String prioridad = vista1.getComboxPrioridad().getSelectedItem().toString();
            String solicitud = vista1.getComboxSolicitud().getSelectedItem().toString();
 
            Cliente nuevo = new Cliente(id, nombre, solicitud, prioridad);
            modelo1.agregarClienteCola(nuevo);
            registro.registrarOperacion("agregar", nuevo);
            
            TablaClientes();
            actualizarContador();
 
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Datos incorrectos o faltantes");
        }
    }
    
    
    
    public void limpiarTablaRegistro() {
        vista1.getTablaActualClientes().setRowCount(0);
    }
 
    
    public void TablaClientes() {
     limpiarTablaRegistro();
    for (Cliente c : modelo1.getCola()) {
       vista1.getTablaActualClientes().addRow(new Object[]{
            c.getID(),
            c.getNombre(),
            c.getTipoSolicitud(),
            c.getPrioridad(), 
         
    });
}
    }
    
    public void actualizarContador() {
    vista1.getLblEnEspera().setText("Clientes en espera: " + modelo1.clientesEnEspera());
}
    
    public void limpiarTablaAtencion() {
        vista1.getTablaAtencionClientes().setRowCount(0);
    }
 
    
    public void TablaAtendidos() {
    limpiarTablaAtencion();
    Cliente c = modelo1.getClienteActual(); {
        if(c !=null){
        vista1.getTablaAtencionClientes().addRow(new Object[]{
            c.getID(),
            c.getNombre(),
            c.getTipoSolicitud(),
            c.getPrioridad(),
        });
    }
}
    }
    
    
    public void atenderSiguiente() {
       
        // Si ya hay un cliente en curso, advertir al usuario
        if (modelo1.getClienteActual() != null && inicioAtencion != null) {
            int opcion = javax.swing.JOptionPane.showConfirmDialog(null,"Hay un cliente siendo atendido.\n" +"¿Desea finalizarlo y pasar al siguiente?","Cliente en curso",javax.swing.JOptionPane.YES_NO_OPTION);
            if (opcion != javax.swing.JOptionPane.YES_OPTION) return;
            finalizarAtencionActual();
            actualizarContador();
        }
 
        modelo1.clienteSiendoAtentido();
        Cliente atendido = modelo1.getClienteActual();
 
        if (atendido != null) {
            // Iniciar cronómetro en el momento exacto
            inicioAtencion = Instant.now();
 
            // Habilitar finalizar, deshabilitar Atender para evitar doble click
            vista1.getBtnFinalizarAtencion().setEnabled(true);
            vista1.getBtnAtender().setEnabled(false);
 
            TablaClientes();
            TablaAtendidos();
        }
    }
         
         private void finalizarAtencionActual() {
             
         Cliente atendido = modelo1.getClienteActual();
        if (atendido == null || inicioAtencion == null) {
            javax.swing.JOptionPane.showMessageDialog(null,
                "No hay ningun cliente siendo atendido.");
            return;
        }
 
        // Calcular segundos reales transcurridos
        long segundos = Instant.now().getEpochSecond() - inicioAtencion.getEpochSecond();
        atendido.setTiempoAtencion((int) segundos);
 
        // Pasar al historial y registrar la acción
        modeloHistorial.agregarAtendido(atendido);
        registro.registrarOperacion("atender", atendido);
        historial.mostrarHistorialCompleto();
 
        // Mostrar resumen de la atención
        javax.swing.JOptionPane.showMessageDialog(null,
            "Atención finalizada.\n" +
            "Cliente: " + atendido.getNombre() + "\n" +
            "Tiempo: " + formatearTiempo(segundos));
 
        // Limpiar estado
        inicioAtencion = null;
 
        // Restaurar botones
        vista1.getBtnFinalizarAtencion().setEnabled(false);
        vista1.getBtnAtender().setEnabled(true);
 
        limpiarTablaAtencion();
   
    
    }
    
    
    public void abrirHistorial() {
    Vista_Gestion_de_Clientes vistaH = new Vista_Gestion_de_Clientes();
    Historial_Atencion_Controlador ctrlH = new Historial_Atencion_Controlador(vistaH, modeloHistorial);
    ctrlH.iniciar();
}
 
    public void eliminarCliente() {
        try {

        int idEliminar = Integer.parseInt(vista1.getTxtIDEliminar().getText());

        Cliente eliminado = null;

        for (Cliente c : modelo1.getCola()) {

            if (c.getID() == idEliminar) {

                eliminado = c;

                break;
            }
        }

        boolean eliminadoCorrectamente =modelo1.eliminarClienteCola(idEliminar);

        if (eliminadoCorrectamente && eliminado != null) {

            registro.registrarOperacion("eliminar", eliminado);
            javax.swing.JOptionPane.showMessageDialog(null, "Cliente eliminado correctamente.");
            TablaClientes();
            vista1.getTxtIDEliminar().setText("");
        }


    } catch (NumberFormatException e) {

        javax.swing.JOptionPane.showMessageDialog(null,"Ingrese un ID válido para eliminar");
    }
        actualizarContador();
    }
 
    
    public void limpiarCamposRegistarCliente() {
        vista1.getTxtID().setText("");
        vista1.getTxtNombre().setText("");
        vista1.getComboxSolicitud().setSelectedIndex(0);
        vista1.getComboxPrioridad().setSelectedIndex(0);
    }
 
    
    public void iniciar() {
        vista1.setTitle("GESTION DE CLIENTES");
        vista1.setLocationRelativeTo(null);
        vista1.setVisible(true);
    }
 
    @Override
    public void actionPerformed(ActionEvent e) {
    }
    public void deshacerUltimaOperacion() {

    String mensaje = registro.deshacerUltimaOperacion(
            modelo1,
            modeloHistorial
    );

    javax.swing.JOptionPane.showMessageDialog(null, mensaje);
      actualizarContador(); 
    
}
    
    private String formatearTiempo(long segundos) {
        if (segundos >= 60) {
            long min = segundos / 60;
            long seg = segundos % 60;
            return min + " min " + seg + " seg";
        }
        return segundos + " seg";
    }
    
    
    public void abrirRegistroOperaciones() {


    Registro_Operaciones_Controlador controladorRegistro = new Registro_Operaciones_Controlador(vista1,registro);

    controladorRegistro.iniciar();
}

    
}
