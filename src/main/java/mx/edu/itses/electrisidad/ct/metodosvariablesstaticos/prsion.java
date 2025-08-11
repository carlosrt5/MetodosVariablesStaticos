/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electrisidad.ct.metodosvariablesstaticos;

/**
 *
 * @author cr430
 */
public class prsion {
    public static void main(String[] args) {
        
        cell cell = new cell("201", false);
        
        System.out.println(cell.getName());
        System.out.println("Calidad de la celda: "  );
        System.out.println("Quality: " + cell.QUALITY);
        
        
    }
}

