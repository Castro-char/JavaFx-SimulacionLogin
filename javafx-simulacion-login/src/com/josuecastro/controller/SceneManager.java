/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.josuecastro.controller;

import com.josuecastro.view.BienvenidaView;
import com.josuecastro.view.LoginView;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javax.swing.JOptionPane;

/**
 *
 * @author informatica
 */
public class SceneManager {
    
    private static SceneManager instanciaSceneManager;
    private Stage escenarioPrincipal;
    private Stage escenarioSecundario;
    private Scene escenaPrincipal;
    
    
    private SceneManager (){
        
    }

    public void cambiarEscenaPrincipal(Pane panelView, int ancho , int alto){
        try{
             escenaPrincipal = new Scene( panelView, ancho, alto);
            this.escenarioPrincipal.setScene(escenaPrincipal);
            this.escenarioPrincipal.sizeToScene();
            this.escenarioPrincipal.show();
        }catch(NullPointerException objetoNulo){
            JOptionPane.showMessageDialog(null,"Error de objeto nulo: Cambiarl Escena Principal");
            objetoNulo.printStackTrace();            
        }catch(Exception errorPadre){
            JOptionPane.showMessageDialog(null,"Error Padre : Cambiar Escena Principal");
            errorPadre.printStackTrace();
        }
    }
    
    public void ventanaLogin(){
        try{
            //Metodo que oculta las opciones de ventna por defecto
            this.escenarioPrincipal.initStyle(StageStyle.TRANSPARENT);
            LoginView loginView = LoginView.getInstanciaLoginView();
            cambiarEscenaPrincipal (loginView,450,500);
            this.escenaPrincipal.setFill(Color.TRANSPARENT);
            new LoginController(loginView);
            
        }catch(NullPointerException objetoNulo){
            JOptionPane.showMessageDialog(null,"Error de objeto nulo: Ventana Login");
            objetoNulo.printStackTrace();            
        }catch(Exception errorPadre){
            JOptionPane.showMessageDialog(null,"Error Padre : Ventana Login");
            errorPadre.printStackTrace();
        }
    }
    
    public void ventanaBienvenida(){
        try{
            //Metodo que oculta las opciones de ventna por defecto
            this.escenarioSecundario.initStyle(StageStyle.TRANSPARENT);
            this.escenarioSecundario.initModality(Modality.APPLICATION_MODAL);
            BienvenidaView bienvenida = new BienvenidaView();
            escenaPrincipal = new Scene(bienvenida , 200,300);
            this.escenarioSecundario.setScene(escenaPrincipal);
            this.escenarioSecundario.sizeToScene();
            this.escenarioSecundario.showAndWait();
            
            LoginView loginView = LoginView.getInstanciaLoginView();
            cambiarEscenaPrincipal (loginView,450,500);
            this.escenaPrincipal.setFill(Color.TRANSPARENT);
            new LoginController(loginView);
            
        }catch(NullPointerException objetoNulo){
            JOptionPane.showMessageDialog(null,"Error de objeto nulo: Ventana Login");
            objetoNulo.printStackTrace();            
        }catch(Exception errorPadre){
            JOptionPane.showMessageDialog(null,"Error Padre : Ventana Login");
            errorPadre.printStackTrace();
        }
    }
    
    
    
    
    public static SceneManager getInstanciaSceneManager() {
        
        if (instanciaSceneManager == null)
            instanciaSceneManager = new SceneManager ();
        return instanciaSceneManager;
    }

    public static void setInstanciaSceneManager(SceneManager instanciaSceneManager) {
        SceneManager.instanciaSceneManager = instanciaSceneManager;
    }

    public Stage getEscenarioPrincipal() {
        return escenarioPrincipal;
    }

    public void setEscenarioPrincipal(Stage escenarioPrincipal) {
        this.escenarioPrincipal = escenarioPrincipal;
    }

    public Stage getEscenarioSecundario() {
        return escenarioSecundario;
    }

    public void setEscenarioSecundario(Stage escenarioSecundario) {
        this.escenarioSecundario = escenarioSecundario;
    }

    public Scene getEscenaPrincipal() {
        return escenaPrincipal;
    }

    public void setEscenaPrincipal(Scene escenaPrincipal) {
        this.escenaPrincipal = escenaPrincipal;
    }
    
    
    
        
    
    
}
