/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.insurance;

/**
 *
 * @author Rowen Rohangwela
 */import java.util.Scanner;
public class Insurance {
 public static void main(String[] args) {
     
     Scanner input  = new Scanner(System.in);  
          System.out.println("enter currennt Year");
          int currentYear = input.nextInt(); 
          System.out.println("enter birth year");
          int birthYear = input.nextInt();           
          int premium = calculatePremium( currentYear , birthYear);           
          System.out.println(" your annual premium is : $ " + premium);
          input.close();  
     
 }
    public static int calculatePremium(int currentYear , int birthYear) {
        int age = currentYear - birthYear;
        int decade = age / 10 ;
        int premium = (decade + 15 )* 20 ;
        return premium ;
      }
         
    }

