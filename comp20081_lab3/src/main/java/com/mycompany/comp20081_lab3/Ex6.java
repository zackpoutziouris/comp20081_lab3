/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.comp20081_lab3;

/**
 *
 * @author ntu-user
 */
import java.util.Deque; //allows us to create deque object
import java.util.LinkedList; //allows us to utilize linked lists

public class Ex6 {
    

    public static void main(String[] args) {
        Deque<Integer> intDQ = new LinkedList(); //creates deque int object
        
        intDQ.addLast(1); //adds elements to bottom of deque 
        intDQ.addLast(2);
        intDQ.addLast(3);
        
        System.out.println(intDQ); //outputs deque
        
        int topPopDQ = intDQ.removeFirst(); //removes top of deque and outputs it
        System.out.println(topPopDQ);
        
        int bottomPopDQ = intDQ.removeLast(); //removes bottom of deque and outputs it
        System.out.println(bottomPopDQ);
        
        System.out.println(intDQ); //outputs deque
    }
    
}