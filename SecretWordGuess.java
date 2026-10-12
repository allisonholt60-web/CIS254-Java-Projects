
import java.util.Scanner;

public class SecretWordGuess {
    public static void main(String[] args) { 
        displayWelcome();
        displayRules();
        String secretWord = ("watermelon");
        giveClue(secretWord);
        Scanner in=new Scanner (System.in);
        System.out.println("Please guess a word.");
        String guess=in.nextLine();
        checkGuess(guess,secretWord);    
        boolean isItCorrect=checkGuess(guess, secretWord);//create the variable called isItCorrect that can hold true or false, and put the result of checkGuess in it.
        displayResult(isItCorrect);//use this variable isItCorrect in the method displayResult
        System.out.println(isItCorrect);
}
    public static void displayWelcome(){
    System.out.println("========================");
    System.out.println("SECRET WORD GUESSING GAME");
    System.out.println("========================");
      }

    public static void displayRules(){
    System.out.println("These are the rules...");
    System.out.println("You have one guess");
    }
    public static void giveClue(String secretWord){
    int length = secretWord.length();
    System.out.println("The secret word has " +length +" letters.");
    }
    public static boolean checkGuess(String guess, String secretWord){
       return guess.equalsIgnoreCase(secretWord);
    }
    public static void displayResult(boolean isItcorrect){// parameter is boolean isItcorrect, this is the information that is needed ("inputs")
        if (isItcorrect==true){
            System.out.println("Congratulations, the guess is correct.");
        }
        else {
            System.out.println("Sorry, that's not the correct word.");
        }
        }

    }
   

