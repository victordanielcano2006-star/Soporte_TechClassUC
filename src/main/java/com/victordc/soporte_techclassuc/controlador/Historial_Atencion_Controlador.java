/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.victordc.soporte_techclassuc.controlador;
import com.victordc.soporte_techclassuc.modelo.Cliente;
import com.victordc.soporte_techclassuc.modelo.Historial_Atencion;
import com.victordc.soporte_techclassuc.vista.Vista_Gestion_de_Clientes;

 
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
/**
 *
 * @author Lian
 */
public class Historial_Atencion_Controlador implements ActionListener {
 
    private Vista_Gestion_de_Clientes vista1;
    private Historial_Atencion modelo;
    
    public Historial_Atencion_Controlador(Vista_Gestion_de_Clientes vista,
        Historial_Atencion modelo) {
        this.vista1 = vista;
        this.modelo = modelo;
    }
 
        public void iniciar() {
        this.vista1.getBtnMostrarTodo().addActionListener(e -> mostrarHistorialCompleto());
        this.vista1.getBtnMostrarTodo1().addActionListener(e -> mostrarHistorialCompleto());
        this.vista1.getBtnBuscarID().addActionListener(e -> buscarPorID());
        this.vista1.getBtnBuscarTipo().addActionListener(e -> filtrarPorTipo());
    
    }
 
    //  Metodos públicos
 
    /**
     * Carga todos los clientes de la LinkedList en la JTable.
     * Actualiza tambien las estadisticas.
     */
    public void mostrarHistorialCompleto() {
         limpiarTabla();
        for (Cliente c : modelo.getHistorial()) {
            agregarFilaTabla(c);
        }
        actualizarEstadisticas();
    }
 
    /**
     * Busca un cliente por ID y, si lo encuentra, muestra solo ese registro.
     * Si no existe, muestra un mensaje al usuario.
     */
    public void buscarPorID() {
        String texto = vista1.getTxtBuscarID().getText().trim();
        if (texto.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(vista1,
                "Ingrese un ID para buscar.", "Campo vacio",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
 
        try {
            int id = Integer.parseInt(texto);
            Cliente encontrado = modelo.buscarPorID(id);
 
            if (encontrado != null) {
                limpiarTabla();
                agregarFilaTabla(encontrado);
            } else {
                javax.swing.JOptionPane.showMessageDialog(vista1,
                    "No se encontro ningun cliente atendido con ID: " + id,
                    "Sin resultados",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
            }
 
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(vista1,
                "El ID debe ser un numero entero.", "Dato invalido",
                javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }
 
    /**
     * Filtra los clientes de la lista según el tipo de solicitud
     * seleccionado en el ComboBox.
     */
    public void filtrarPorTipo() {
        int seleccion = vista1.getComboxBuscarTipo().getSelectedIndex();
 
        if (seleccion == 0) {
            javax.swing.JOptionPane.showMessageDialog(vista1,
                "Seleccione un tipo de solicitud para filtrar.", "Sin seleccion",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
 
        String tipo = vista1.getComboxBuscarTipo().getSelectedItem().toString();
        List<Cliente> resultado = modelo.buscarPorTipo(tipo);
 
        limpiarTabla();
 
        if (resultado.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(vista1,
                "No hay clientes atendidos con tipo: " + tipo,
                "Sin resultados",
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
        } else {
            for (Cliente c : resultado) {
                agregarFilaTabla(c);
            }
        }
    }
 
    /**
     * Actualiza las etiquetas de total de atendidos y promedio de atención.
     * Llamado cada vez que se agrega un cliente al historial o se muestra todo.
     */
    public void actualizarEstadisticas() {
        vista1.getLblTotalAtendidos().setText(
            String.valueOf(modelo.getTotalAtendidos())
        );
        vista1.getLblPromedio().setText(
            String.format("%.1f seg", modelo.getPromedioTiempoAtencion())
        );
    }
 
    /**
     * Agrega una fila a la JTable con los datos del cliente.
     *
     * @param c Cliente a mostrar.
     */
    public void agregarFilaTabla(Cliente c) {
        vista1.getModeloTabla().addRow(new Object[]{
            c.getID(),
            c.getNombre(),
            c.getTipoSolicitud(),
            c.getPrioridad(),
            c.getTiempoAtencion()
        });
    }
 
    /**
     * Limpia todas las filas de la JTable.
     */
    public void limpiarTabla() {
        vista1.getModeloTabla().setRowCount(0);
    }
 
    
 
    @Override
    public void actionPerformed(ActionEvent e) {
        // Reservado para listeners adicionales
    }
}
 