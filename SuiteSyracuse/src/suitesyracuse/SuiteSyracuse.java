/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package suitesyracuse;
import java.util.Scanner;

/**
 *
 * @author adrie
 */
public class SuiteSyracuse {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);
        System.out.print("Entrez un entier positif");
        long n = clavier.nextLong();
        
        int NBetapes = 0;
        long ValMax = n;
        
        System.out.println(n);
        while (n>1) {
            if (n % 2 == 0) {
                n = n / 2;
        } else {
                n = 3 * n + 1;
            }
            System.out.print(" => " + n);
            
            NBetapes++;
            if (n > ValMax) {
                ValMax = n;
            }
                
        }
        System.out.println();
        System.out.println("Nombre d'etapes : " + NBetapes);
        System.out.println("Plus haute valeur atteinte : " + ValMax);
    }
}    
    

            
                
            
        
        
    
    

