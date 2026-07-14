/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.josuecastro.controller;

import com.josuecastro.view.LoginView;

/**
 *
 * @author informatica
 */
public class LoginController {
    
    private final LoginView LOGIN_VIEW;
    public LoginController (LoginView loginView){
        this.LOGIN_VIEW = loginView;
    }
    
    public void  construirAcciones (){
        this.LOGIN_VIEW.getBtnCerrarVentana().setOnMouseClicked(
        (e)->{
            System.exit(0);
            
        }
                
        );
    }
    
}
