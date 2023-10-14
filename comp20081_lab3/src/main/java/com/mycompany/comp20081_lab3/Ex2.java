package com.mycompany.comp20081_lab3;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ntu-user
 */
import java.util.Scanner;

public class Ex2 {
    
    public static void main(String[] args) {
        int[] myArray = new int[5];
        Scanner userIn = new Scanner(System.in);
    
        System.out.println("Enter integer value for first element:");
        int firstElement = userIn.nextInt();
        myArray[0] = firstElement;
        myArray[1] = 12;
        myArray[2] = 14;
        myArray[3] = 16;
        myArray[4] = 18;
        
        for (int i = 0; i < 5; i++) {
            System.out.print(i + " ");
            System.out.println(myArray[i]);
        }

    }
    
}
