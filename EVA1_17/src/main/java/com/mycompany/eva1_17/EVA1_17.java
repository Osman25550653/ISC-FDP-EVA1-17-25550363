/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_17;

import java.util.Scanner;

/**
 *
 * @author osman
 */
public class EVA1_17 {

    public static void main(String[] args) {
          Scanner captu = new Scanner(System.in);
         int dia;
         System.out.println("Numero del dia de la semana:");
          dia = captu.nextInt();
          if(dia == 1){
              System.out.println("Domingo");}
              else if(dia == 2){
                  System.out.println("Lunes");}
          else if(dia == 3){
                  System.out.println("Martes");}
          else if(dia == 4){
                  System.out.println("Miercoles");}
          else if(dia == 5){
                  System.out.println("Jueves");}
          else if(dia == 6){
                  System.out.println("Viernes");}
          else if(dia == 7){
                  System.out.println("Sabado");}
          
          }
         
    }

