/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.comp20081_lab3;

/**
 *
 * @author ntu-user
 */
import java.util.Stack; //allows us to use stacks

public class Ex4 {
    
    public static void main(String[] args) {
        Stack<String> animals = new Stack<String>(); //create new stack
        animals.push("Dog"); //add elements to the stack
        animals.push("Horse");
        animals.push("Cat");
        
        System.out.println(animals); //output the stack
        
        String poppedElement = animals.pop(); //remove top element and output it
        System.out.println(poppedElement);
        
        String topElement = animals.peek(); //output the top element
        System.out.println(topElement);

        boolean isValueInStack = animals.contains("Horse"); //checks if Horse is in the stack returns true/false
        int index = 0; //used to find the index which Horse is in
        
        for (String element: animals) { //iterate through the stack
            if (element.equals("Horse")){ //If Horse is found
                System.out.println("Horse found at index " +index); //Output its found + index
            } else if (!isValueInStack) { //if its not found 
                System.out.println("Horse is not in the stack"); //output its not found
            }
            index++; //index added
        }
    }
    
}
