/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.comp20081_lab3;

/**
 *
 * @author ntu-user
 */
import java.util.Queue; //allows us to use queue class
import java.util.LinkedList; //allwos us to utilize linekd lists

public class Ex5 {
    
    public static void main(String[] args) {
        Queue<Integer> intQ = new LinkedList(); //creates int queue object
        
        intQ.offer(1); //adds elements to the queue
        intQ.offer(2);
        intQ.offer(3);
        
        System.out.println(intQ); //outputs the queue
        
        int poppedElement = intQ.remove(); //removes and displays element from queue
        System.out.println(poppedElement);
        
        System.out.println(intQ); //outputs the queue
    }
    
}