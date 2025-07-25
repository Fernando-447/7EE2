/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.BorderLayout;
import util.fondo.PanelConFondo;
import vista.buscarMaterial.VistaListaMaterial;

/**
 *
 * @author Mr.Robot
 */
public class ControladorVistaListaMaterial {
    private VistaListaMaterial vista = null;

    public ControladorVistaListaMaterial(VistaListaMaterial vista) {
        this.vista = vista;
        cargarFondo();
        cargarEventos();
    }
    private void cargarFondo() {
        vista.getjPFondo().setLayout(new BorderLayout());
        vista.getjPFondo().add(new PanelConFondo("/util/imagenes/fondoPrestamosYMaterial.jpg"), BorderLayout.CENTER);
        vista.getjPFondo().revalidate();
        vista.getjPFondo().repaint();
    }
    
    private void cargarEventos() {
        // #Pendiente
    }
}