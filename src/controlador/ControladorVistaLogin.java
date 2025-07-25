/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import util.fondo.PanelConFondo;
import vista.login.VistaLogin;

/**
 *
 * @author Mr.Robot
 */
public class ControladorVistaLogin {
    private VistaLogin vista = null;

    public ControladorVistaLogin(VistaLogin vista) {
        this.vista = vista;
        cargarFondo();
        cargarEventos();
    }
    private void cargarFondo() {
        vista.getjPFondo().setLayout(new BorderLayout());
        vista.getjPFondo().add(new PanelConFondo("/util/imagenes/fondoLogin.jpg"), BorderLayout.CENTER);
        vista.getjPFondo().revalidate();
        vista.getjPFondo().repaint();
    }
    
    private void cargarEventos() {
        vista.getBtnIniciarSesion().addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            iniciarSesion();
        }
    });
    }
    
    private void iniciarSesion() {
    // #Pendiente
    }
}
