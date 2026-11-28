//page 174 exercise 11-4
import java.util.Scanner;
public class MainRat {
    public static void main(String[] Ags){
    Scanner scnr = new Scanner(System.in);
    Rational rational1 = new Rational();

        System.out.println("What is the numerator?");
        int numerator = scnr.nextInt();
        System.out.println("What is the denominator?");
        int denominator = scnr.nextInt();
        System.out.println("The integer is "+numerator+". The denominator is " + denominator);
        rational1.setNumerator(numerator);
        rational1.setDenominator(denominator);
        rational1.printItAlready();
        rational1.newInitializer();
        rational1.setNegate();
        
        
    }
}