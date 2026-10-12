/**Assignment 4A
   Description: This program asks the user to input two adjectives and two nouns and then outputs a short story using those words.
   @author Allison Holt
   @since Sept. 12, 2026
 */
import java.util.Scanner;
public class Vacations {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Adjective: ");
        String adj1 = in.nextLine();
        System.out.print("Adjective: ");
        String adj2 = in.nextLine();
        System.out.print("Noun: ");
        String noun1 = in.nextLine();
        System.out.print("Noun: ");
        String noun2 = in.nextLine();
        System.out.println();
        System.out.println("A vacation is when you take a trip to some " + adj1 + " place with your " + adj2 + " family.");
        System.out.println("Usually you go to some place that is near a/an " + noun1 + " or up on a/an " + noun2 + ".");
    }
}
