/**
 * CodingBat String-2.
 *Assignment 8B
 * @Allison Holt
 * @V1
 */
public class CodingBatString2 {

public static void main(String[] args) {
String str="Globalcats";
String doubled=doubleChar(str);
System.out.println("Every character is doubled in your word " + doubled);
Boolean catsanddogs=catDog(str);
System.out.println("There are an equal number of instances of cats and dog in your string, true or false?:" +catsanddogs);
}

    /**
     * Given a string, return a string where for every char in the original,
     * there are two chars.
     *
     * @param str input string
     * @return result string
     */
    public static String doubleChar(String str) {
    String strresult=""; 
       for (int i=0; i<str.length(); i++) {
       char ati=str.charAt(i);
       strresult = strresult + ati + ati;
   }
    return strresult;
}
 
    /**
     * Return true if the string "cat" and "dog" appear the same number of times
     * in the given string.
     *
     * @param str input string
     * @return result boolean
     */
    public static boolean catDog(String str) {
    int cat=0;
    int dog=0;
        for (int i = 0; i <= str.length()-3; i++) {
        if (str.substring(i,i+3).equals("cat")) {
         cat++;
    }
         if (str.substring(i,i+3).equals("dog")){
        dog++;
    }
}
         if (cat==dog){
         return true;
    }
      else{
      return false;
    }
}
  }  
  
