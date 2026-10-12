/**
 * CIS Exercise 8A CodingBat String-1.
 *
 * @Allison Holt
 * @version 1
 */
public class BatString1 {
public static void main(String[] args) {
String str="Houses";
String a="Cat";
String b="Toy";
String firsthaf=firstHalf(str);
System.out.println("The first half of your string is" + firsthaf);
String noend= withoutEnd(str);
System.out.println("The string wthout first and last letter is " + noend);
String ThreeCopies= extraEnd(str);
System.out.println("The string with 3 copies of last 2 letters is " + ThreeCopies);
String con=conCat(a, b);
System.out.println("The two strings concatanated together is " + con);
 //int dollars = 3;
 int dollars = 4;
 int cents = 49;
 cents=dollars;
 System.out.println("Cents is " + cents);

}
    /**
     * Given a string of even length, return the first half. So the string
     * "WooHoo" yields "Woo".
     *
     * @param str input string
     * @return result string
     */
    public static String firstHalf(String str) {
    Integer halfstring=str.length()/2;
   if (str.length()%2==0) {
     return str.substring(0,halfstring);
   }
   else{
    return ("The word does not have an even number of letters.");
 }
    }
    /*
     * Given a string, return a version w/o the first and last char. So "Hello"
     * yields "ell". The string length will be at least 2.
     *
     * @param str input string
     * @return result string
     */
    public static String withoutEnd(String str) {
         return str.substring(1,(str.length()-1));
    }

    /**
     * Given a string, return the string made of its first two chars, so the
     * String "Hello" yields "He". If the string is shorter than length 2,
     * return whatever there is, so "X" yields "X", and the empty string ""
     * yields the empty string "".
     *
     * @param str input string
     * @return result string
     */
    public static String firstTwo(String str) {
         if (str.length()>=2){
  return str.substring(0,2);
  }
  else if (str.length()==1){
    return str.substring(0);
  }
  else{
    return ("");
  }
    }

    /**
     * Given a string, return a new string made of 3 copies of the last 2 chars
     * of the original string. The string length will be at least 2.
     *
     * @param str input string
     * @return result string
     */
    public static String extraEnd(String str) {
    int last = str.length()-1;
    int secondToLast = str.length()-2;
    String str1= str.substring(secondToLast,str.length());
    return str1.concat(str1).concat(str1);
    }

    /**
     * Given two strings, append them together (known as "concatenation") and
     * return the result. However, if the concatenation creates a double-char,
     * then omit one of the chars, so "abc" and "cat" yields "abcat".
     *
     * @param a first string
     * @param b second string
     * @return result string
     */
    public static String conCat(String a, String b) {
if (a.isEmpty()) {
    return b;
  }
  if (b.isEmpty()){
    return a;
  }
  char alast = a.charAt(a.length()-1);
  char bfirst= b.charAt(0);
  if (alast==bfirst){
    b=b.substring(1);
    return a.concat(b); 
  }
  else {
   return a.concat(b); 
 }
    }

}