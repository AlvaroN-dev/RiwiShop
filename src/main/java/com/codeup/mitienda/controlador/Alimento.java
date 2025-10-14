/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.codeup.mitienda.controlador;

/**
 *
 * @author anonimo
 */
public class Alimento extends Productos{

    public Alimento(String name, double price) {
        super(name, price);
    }

    @Override
    public String getDescription() {
        
        return "Alimento - " + getName();
    }
    
}
