/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.codeup.mitienda.controlador;

/**
 *
 * @author anonimo
 */
public abstract class Productos {
    private String name;
    private double price;

    public Productos(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
    
    
    
    public abstract String getDescription();
    
    
    
    
}
