/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.josuecastro.controller;

import com.josuecastro.model.Usuario;
import com.josuecastro.view.LoginView;
import javafx.stage.Stage;
import javax.swing.JOptionPane;

/**
 *
 * @author informatica
 */
public class LoginController {

    private final LoginView LOGIN_VIEW;
    private double ejeX = 0;
    private double ejeY = 0;
    private Stage escenario = SceneManager.getInstanciaSceneManager().getEscenarioPrincipal();

    public LoginController(LoginView loginView) {
        this.LOGIN_VIEW = loginView;
        this.construirAcciones();
    }

    public void construirAcciones() {
        this.LOGIN_VIEW.getBtnCerrarVentana().setOnMouseClicked(
                (e) -> {
                    System.exit(0);

                }
        );
        this.LOGIN_VIEW.setOnMouseClicked(
                (evento) -> {
                    ejeX = evento.getSceneX();
                    ejeY = evento.getSceneY();
                    
                    System.out.println("Desplazamiento total X" + ejeX);
                    System.out.println("Desplazamiento total Y" + ejeY);

                }
        );

        this.LOGIN_VIEW.setOnMouseDragged(
                (evento) -> {
                    double ejeXVentanaDesplazamiento = evento.getScreenX();
                    double ejeYVentanaDesplazamiento = evento.getScreenY();
                    
                    System.out.println("X" + ejeX);
                    System.out.println("Y" + ejeY);
                    
                    System.out.println("X d" + (ejeXVentanaDesplazamiento - ejeX) );
                    System.out.println("Y d" + (ejeYVentanaDesplazamiento - ejeY) );
                    
                    escenario.setX(ejeXVentanaDesplazamiento - ejeX);
                    escenario.setX(ejeYVentanaDesplazamiento - ejeY);
                    

                }
        );
        this.LOGIN_VIEW.getBtnIniciarSesion().setOnMouseClicked(
        (evento)->{
            iniciarSesion();
        }
        
        );
        
    }
    private AuthSistema authSistema = new AuthSistema();
    public void iniciarSesion(){
        String nombreUsuario = this.LOGIN_VIEW.getTxtNombreUsuario().getText().trim();
        String calve = this.LOGIN_VIEW.getPwdClave().getText().trim();
        
        if (nombreUsuario.isEmpty()){ 
            JOptionPane.showMessageDialog(null,
                    "No deje el Campo Nombre Usuario Vacio");
        this.LOGIN_VIEW.getTxtNombreUsuario().getStyleClass().add("empty");
        }else if (calve.isEmpty()){
            this.LOGIN_VIEW.getTxtNombreUsuario().getStyleClass().remove("empty");
            this.LOGIN_VIEW.getPwdClave().getStyleClass().add("empty");
                JOptionPane.showMessageDialog(null,
                        "No deje el Campo Contraseña Vacio");
        }else {
            this.LOGIN_VIEW.getPwdClave().getStyleClass().remove("empty");
            Usuario usuario = authSistema.login(nombreUsuario, calve);
            if(usuario == null)
                JOptionPane.showMessageDialog(null, "Valide sus Credenciales");
            else
                JOptionPane.showMessageDialog(null, "Hola");
        }
    }
}
