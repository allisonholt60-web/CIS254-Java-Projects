/**Assignment 7B
 * This program calculates the total pay for an employee based on their base pay and hours worked. It checks for minimum wage and maximum hours constraints, and calculates overtime pay if applicable.
 * @author Allison Holt
 * @since 10032026
 */

import java.util.Scanner;

public class FooCorporation {
        final static double MIN_WAGE=8.0;
        final static int MAX_HOURS=60;
        final static int REGULAR_HOURS=40;

     public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double basePay=0;
        double hoursWorked=0;
        //double overTimeHours=0;
        System.out.println("Enter the employee name (Employee 1, Employee 2, Employee 3):");
        String person = in.nextLine();
       if (person.equals("Employee 1")){
            basePay=7.5;
            hoursWorked=35.0;
        } 
        else if (person.equals ("Employee 2")){
            basePay=8.2;
            hoursWorked=47.0;
        } 
        else if (person.equals ("Employee 3")){
            basePay=10.0;
            hoursWorked=70.0;
        }
        else{
            System.out.println("Error: Employee name not recognized.");
            return;
        }
         if (basePay<MIN_WAGE){
             System.out.println("Error: Employee's base pay is less than minimum wage");
        }
       
        if (hoursWorked>MAX_HOURS){
            System.out.println("Error: Employee worked more than 60 hours");
        }
        if (basePay>=MIN_WAGE && hoursWorked<=MAX_HOURS){
        double totalPay = calculatePay(basePay, hoursWorked);
        System.out.println("The total pay is: " + totalPay);
         }
        }

        public static double calculatePay(double basePay, double hoursWorked){
          //  double overTimeHours = 0;
        if (hoursWorked<=REGULAR_HOURS){
            double totalPay=basePay*hoursWorked;
            return totalPay;
        } 
        else if (hoursWorked>REGULAR_HOURS){
            double overTimeHours=hoursWorked-REGULAR_HOURS;
            double totalPay= (40*basePay)+(overTimeHours*basePay*1.5);
            return totalPay;
       }
        return hoursWorked;
    }
        }
    
