package com.mycompany.comp20081_lab3;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ntu-user
 */
import java.util.Vector; //allows us to use vectors in Java

public class Ex1 {

    public static void main(String[] args) {
        Vector<String> mammals = new Vector<String>(); //declare new vector string object
        mammals.add("Dog"); //add elements to the vector
        mammals.add("Horse");
        mammals.add(1, "Cat"); //add element in index 1 in the vector
        
        System.out.println(mammals); //output the vector
        
        Vector<String> animals = new Vector<String>(); //create new vector string object
        animals.add("Crocodile"); //add elements to the vector
        animals.addAll(mammals); //add the vector mammals to the vector animals
        
        System.out.println(animals); //output the vector
    }
    
}
