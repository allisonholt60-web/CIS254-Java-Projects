

import java.util.Scanner;

public class IsAbecedarian {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a word:");
        String input = in.nextLine();
        if (isAbecedarian(input)){
            System.out.print("The word is an Abecedarian.");
        }
        else{
            System.out.println("The word is not an Abecedarian.");
        }  
    }

       public static boolean isAbecedarian(String input){
        for (int i=0;i<input.length()-1;i++){
            char left=input.charAt(0);
            char leftPlusOne=input.charAt(1);
            if (left>leftPlusOne){
            return false; 
        }              
       }
            
           return true;
         
     }
       }