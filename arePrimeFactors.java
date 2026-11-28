import java.util.Scanner;

public class arePrimeFactors {
    public static void main(String[] Args){
    Scanner in=new Scanner (System.in);
    System.out.println("Give an integer.");
    int userInteger=in.nextInt();
    System.out.println("Give a list of 5 integers.");
    int userArray[]=new int[5];
    for(int i=0; i<5;i++){
        userArray[i]=in.nextInt();
    }
    System.out.println("The product of your array integers is equal to the first integer you provided and the numbers in the array are all prime." + primeTest(userInteger, userArray));
    }
    public static boolean primeTest(int userInteger, int userArray[]){
            int product=userArray[0]*userArray[1]*userArray[2]*userArray[3]*userArray[4];
            if(product!=userInteger){
                return false;
            }
           for (int i=0; i<5;i++){
           if (!isPrime(userArray[i])) {
            return false;
         }
          
       } 
        return true;

    }
    //prime check helper method, whenever this helper method is called, whatever number is currently in the array gets passed to this helper method.  i've given it the temporary name "num"
    public static boolean isPrime(int num){
        if (num<2){
            return false;
        }
        for (int i=2;i*i<=num;i++){// i*i<=num is shortcut equivalent to checking up to the square rootof num ie i<=sqrt(num)
            if(num%i==0) return false;
        }
        return true;
    }
    
}

