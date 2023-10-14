package com.mycompany.comp20081_lab3;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ntu-user
 */
import java.util.Scanner; //allows us to use scanners

public class Ex2 {
    
    public static void main(String[] args) {
        int[] myArray = new int[5]; //declare array with 5 elements
        Scanner userIn = new Scanner(System.in); //declare scanner object to get user input
    
        System.out.println("Enter integer value for first element:"); //prompt user to enter data
        int firstElement = userIn.nextInt(); //user input assigned to int object
        myArray[0] = firstElement; //add user input to the array
        myArray[1] = 12; //fill the array with integers
        myArray[2] = 14;
        myArray[3] = 16;
        myArray[4] = 18;
        
        for (int i = 0; i < 5; i++) { //output the array contents by looping though the array
            System.out.print(i + " ");
            System.out.println(myArray[i]); 
        }

    }
    
}
