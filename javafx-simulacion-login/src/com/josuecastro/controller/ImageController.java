/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.josuecastro.controller;

import javafx.scene.image.Image;

/**
 *
 * @author informatica
 */
public class ImageController {
    private final String RUTA_IMAGENES = "/com/josuecastro/resource/";
    
    /**
     * Metodo que utiliza  el patron  factory , para  crear  diferentes  imagenes y retornaras
     * @param nombreImagen El nombre de la imagen a crear
     * @return La imagen mostrar
     */
    
    public Image getImageLogin ( String nombreImagen){
        Image imagenMostrar;
        
        switch (nombreImagen){
            case "Logo":
                imagenMostrar = new  Image(RUTA_IMAGENES + "miles-morales-fortnite.gif");
                
                break;
                
            default:      
                imagenMostrar = new  Image(RUTA_IMAGENES + "miles-morales-fortnite.gif");
        }
        return imagenMostrar;
    }
}
