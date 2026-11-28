import java.util.Scanner;

public class oddSum {

        public static int oddSumRecursive(int n){
            if (n == 1) {
            return 1;
        } else{ 
            int y;
            y=oddSumRecursive(n-2);
            int result=y+n; 
            return result;
       }
        
        }

    public static void main(String[] Args){
        System.out.println("Give me an odd integer.");
        Scanner in=new Scanner (System.in);
        int n=in.nextInt();
        oddSumRecursive(n);
        System.out.println(oddSumRecursive(n));
    }
}
