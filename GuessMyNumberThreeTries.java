/** Assignemnt 6B
 *  * This program builds on the guess my number prgram to allow 3 guesses.
 * @author Allison Holt
 * @since 09262026
 */
import java.util.Scanner;
import java.util.Random;
/** Assignemnt 6B
 *  * This program builds on the guess my number prgram to allow 3 guesses.
 * @author Allison Holt
 * @since 09262026
 */
public class GuessMyNumberThreeTries {
    public static void main(String[] args) {
        System.out.println("I'm thinking of a number between 1 and 100 (including both).  Can you guess what it is?");
        Scanner in=new Scanner (System.in);
        System.out.println("Guess a number.");
        int usernum=in.nextInt();
        //System.out.println("You guessed: " + usernum);
        Random rand1 = new Random();
        int min = 1;
        int max = 100;
        int num1 = rand1.nextInt(max - min + 1) + min;
        if (usernum==num1){
            System.out.println("Correct! You guessed the number.");
        }
        else if (usernum<num1){
            System.out.println("Too low!");
        }
        else{
            System.out.println("Too high!");
        }
        System.out.println("Guess again!");
        int usernum2=in.nextInt();
         if (usernum2==num1){
            System.out.println("Correct! You guessed the number.");
        }
        else if (usernum2<num1){
            System.out.println("Too low!");
        }
        else{
            System.out.println("Too high!");
        }
        System.out.println("Guess again!");
        int usernum3=in.nextInt();
         if (usernum3==num1){
            System.out.println("Correct! You guessed the number.");
        }
        else{
            System.out.println("Sorry, wrong again. The number I was thinking of is " + num1);
        }
        }
    }  
        
    


