/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.comp20081_lab3;

/**
 *
 * @author ntu-user
 */
import java.util.LinkedList; //allows us to create linked list objects

public class Ex7 {
    
     public static void main(String[] args) {
        LinkedList<String> animals = new LinkedList(); //creates linked list string object
        
        animals.add("Dog"); //adds elements to linked list and outputs it
        animals.add("Cat");
        animals.add("Cow");
        System.out.println(animals); 
        
        animals.add(0, "Horse"); //adds Horse to 1st element and outputs linked list
        System.out.println(animals); 
        
        String firstElement = animals.get(0); //gets 1st element and outputs it
        System.out.println(firstElement);
        
        animals.set(2, "Elephant"); //replaces 3rd element with Elelphant and outputs linked list
        System.out.println(animals);
        
        animals.remove(0); //removes 1st element and outputs the linked list
        System.out.println(animals);
     }
     
}