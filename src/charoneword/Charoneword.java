/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package charoneword;

import javax.swing.*;

/**
 *
 * @author Contributor
 */
public class Charoneword {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        //word letter progam
        char word2 = ' ';
        /* word2 = JOptionPane.showInputDialog("Enter word");
        word = word2.charAt(5);
        System.out.println(word);
        
        //word count program
        String ror = "";
       
        
        ror  =  JOptionPane.showInputDialog("enter word");
        
        System.out.println(ror.length());*/
        int a = 12;

        word2 = JOptionPane.showInputDialog("Enter letter").charAt(0);
        switch (word2) {
            case 'a':

                
                System.out.println("hello" + Math.random() * a);
                break;

            case 'b':
                System.out.println("Bye");
                break;
            case 'c':
                System.out.println("Cool");
                break;
            default:
                System.out.println("Maybe");
        }

    }

}
