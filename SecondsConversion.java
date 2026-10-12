/**Assignment 4B
    Description: This program converts a number of seconds into hours, minutes and seconds.
   @author Allison Holt
   @since Sept. 12, 2026
 */


import java.util.Scanner;
public class SecondsConversion {
    static final int SECONDS_IN_HOUR = 3600;
    static final int SECONDS_IN_MINUTE = 60;
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number of seconds: ");
        int seconds = in.nextInt();
        int hours = seconds / SECONDS_IN_HOUR;
        int minutes = (seconds % SECONDS_IN_HOUR) / SECONDS_IN_MINUTE;
        int remainingSeconds = seconds-(hours*SECONDS_IN_HOUR+minutes*SECONDS_IN_MINUTE);
        System.out.printf("%d seconds = %d hours, %d minutes, and %d seconds.", seconds, hours, minutes, remainingSeconds);
    }
}


