/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Shapes;

/**
 *
 * @author Carol
 */
public abstract class Shape {
    protected String colour = "green";
     private boolean isFilled = true;

    public String getColour() {
        return colour;
    }

    public void setColour(String color) {
        this.colour = color;
    }

    public boolean isIsFilled() {
        return isFilled;
    }

    public void setIsFilled(boolean isFilled) {
        this.isFilled = isFilled;
    }
    
    public abstract double getArea();
}
