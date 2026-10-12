/**Week 5: Assignment 5B
   Description: This program organizes input/output code into multiple methods and writes methods to compute mathematical functions.
   @author Allison Holt
   @since Sept. 26, 2026*/


import java.util.Scanner;

public class Multiadd {

    public static double multiadd(double a, double b, double c) {
        return a * b + c;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double firstone = 1;
        double secondone = 2;
        double thirdone = 3;
        double result = multiadd(firstone, secondone, thirdone);
        System.out.printf("Invoke multiadd with (%f, %f, %f): %f%n", firstone, secondone, thirdone, result);
        double pi = Math.PI;
        double trigresult = (Math.sin(pi/4) + Math.cos(pi/4)/2);
        double logresult = (Math.log(10) + Math.log(20));
        System.out.printf("(sin(pi/4) + cos(pi/4)/2): %f\n", trigresult);
        System.out.printf("(log(10) + log(20)): %f", logresult);
        sc.close();
    }
}
