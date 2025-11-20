/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package classesandobjects;

import Shapes.Rectangle;
import Shapes.Shape;
import Shapes.Triangle;

/**
 *
 * @author User
 */
public class ClassesAndObjects {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Triangle tri1 = new Triangle();
        System.out.println(tri1);
        Triangle tri2 = new Triangle();
        Triangle tri3 = new Triangle();
        Triangle tri4 = new Triangle();
        Triangle tril5 = new Triangle();
        Triangle tri6 = new Triangle();
        
        int[] sideLength = new int[18];
        // The legnth of a triangle's side will be first, then the length of tri2's sides etc
        
        sideLength[0] = 5;
        sideLength[1] = 8;
         sideLength[2] = 9;
          
          //tri5(4,7,2)
           sideLength[12] = 4;
           sideLength[13] = 7;
           sideLength[14] = 2;
             
             // We want to set the middle side of each triangle to be 3
             
              sideLength[1] = 3;
              sideLength[4] = 3;
              sideLength[7] = 3;
              sideLength[10] = 3;
              sideLength[13] = 3;
              sideLength[16] = 3;
              
              Person carol = new Person();
              carol.favTriangle = tri4;
              
              Rectangle rect1 = new Rectangle();
              
              System.out.println(rect1.getArea());
             //  Shape shape = new Shape();
             //that means it can not be instanciated
             System.out.println(rect1.getColour());
    }
    
}
