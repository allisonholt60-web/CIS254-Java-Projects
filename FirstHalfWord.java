import java.util.Scanner;

public class FirstHalfWord {


public static void main(String[] args) {
 Scanner in = new Scanner(System.in);
 System.out.println ("Enter a word with an even number of letters.");
 String input = in.nextLine();
 final int len=input.length();
 if (isEv(len)){
   //Integer halfstring=0;
   Integer halfstring=(len)/2;
   System.out.println("The first half of your word is " +input.substring(0,halfstring));
 }

 else{
    System.out.println("The word does not have an even number of letters.");
 }
 
}

  public static boolean isEv(final Integer len){
  if (len%2==0){
    return true;
  }
  else {
    return false;
  }
}

}
