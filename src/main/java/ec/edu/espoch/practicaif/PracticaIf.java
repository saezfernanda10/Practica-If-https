/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.practicaif;

import java.util.Scanner;

public class PracticaIf {

    public static void main(String[] args) {
        
        Scanner usuario= new Scanner(System.in);
        
        int edad;
        
        do
        {
                System.out.println("Ingrese su edad");
                edad=usuario.nextInt();
                
        }while(edad!=65);           
    }
}
