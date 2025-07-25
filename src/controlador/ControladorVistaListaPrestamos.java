/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.BorderLayout;
import util.fondo.PanelConFondo;
import vista.prestamo.VistaListaPrestamos;

/**
 *
 * @author Mr.Robot
 */
public class ControladorVistaListaPrestamos {
    private VistaListaPrestamos vista = null;

    public ControladorVistaListaPrestamos(VistaListaPrestamos vista) {
        this.vista = vista;
        cargarFondo();
        cargarPrestamos();
        cargarEventos();
    }
    
    private void cargarFondo() {
        vista.getjPFondo().setLayout(new BorderLayout());
        vista.getjPFondo().add(new PanelConFondo("/util/imagenes/fondoPrestamosYMaterial.jpg"), BorderLayout.CENTER);
        vista.getjPFondo().revalidate();
        vista.getjPFondo().repaint();
    }
    
    private void cargarPrestamos() {
        // #Pendiente
    }
    
    private void cargarEventos() {
        // #Pendiente
    }
}
