/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.comp20081_lab3;

/**
 *
 * @author ntu-user
 */
public class Ex3 {
    
    public static void main(String[] args) {
        int[][] myArray = {{1,2},{3,4}}; //creates 2D array rows first , then columns
        
        for (int i = 0; i < myArray.length; i++) { //iterates through the 2D array outputting all the values
            for (int j = 0; j < myArray[i].length; j++) {
                System.out.print(myArray[i][j] + " "); //outputs the all columns for each row then moves on to the next row
            }
            System.out.println(); //movs on to the next line
        }
    }
    
}
