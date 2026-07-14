/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.josuecastro.system;

import com.josuecastro.controller.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 *
 * @author informatica
 */
public class ClasePrincipal extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    launch (args);    
    }
    
    @Override
    public void start (Stage EscenarioRaiz){
        SceneManager.getInstanciaSceneManager().setEscenarioPrincipal(EscenarioRaiz);
        SceneManager.getInstanciaSceneManager().ventanaLogin();
        
    }
    
}
