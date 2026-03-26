/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadoramédia;

import java.util.Scanner;

/**
 *
 * @author lelec
 */
public class CalculadoraMédia {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       
    
        
        Scanner sr = new Scanner(System.in);
        
        System.out.println("Qual seu nome?");
        
        String nome = sr.nextLine();
        
        System.out.println("Digite a primeira nota:" );
        
        float n1 = sr.nextFloat();
        
        System.out.println("Digite a segunda nota:");
        
        float n2 = sr.nextFloat();
        
          float m  = (n1 + n2)/2;
          
          System.out.println("Ola," + nome + ",sua media é:" + m);
          
          if(m>=7){
              System.out.println ("Voce esta aprovado!");
          
          }else{
              System.out.println("Você esta reprovado!");
          }  
    }
    
}
