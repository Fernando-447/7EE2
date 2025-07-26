/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.impl.AdministradorDAOImpl;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.Administrador;
import util.fondo.PanelConFondo;
import vista.login.VistaLogin;

/**
 *
 * @author Mr.Robot
 */
public class ControladorVistaLogin {
    private VistaLogin vista = null;
    private AdministradorDAOImpl administradorDAO = null;

    public ControladorVistaLogin(VistaLogin vista) {
        this.vista = vista;
        administradorDAO = new AdministradorDAOImpl();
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
        String correo = vista.getTxtCorreo().getText();
        String contraseña = new String(vista.getjPassContraseña().getPassword());

        if(correo.isEmpty() || contraseña.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Ingrese todos los datos solicitados", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
        }
        List<Administrador> lista = administradorDAO.listar();

        for(Administrador a: lista) {
            if(correo.equals(a.getCorreo()) && contraseña.equals(a.getContraseña())) {
                JOptionPane.showMessageDialog(vista, "Acceso permitido");
                // Insertar vista principal
                return;
            }
        }
        JOptionPane.showMessageDialog(vista, "Acceso denegado");
    }
}