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
        Vector<String> mammals = new Vector<String>();
        mammals.add("Dog");
        mammals.add("Horse");
        mammals.add(1, "Cat");
        
        System.out.println(mammals);
        
        Vector<String> animals = new Vector<String>();
        animals.add("Crocodile");
        animals.addAll(mammals);
        
        System.out.println(animals);
    }
    
}
