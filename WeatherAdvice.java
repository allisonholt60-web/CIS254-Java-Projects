import java.util.Scanner;
public class WeatherAdvice {
      public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the temperature today in degrees celsius. ");
        int temp = sc.nextInt();
        if (temp>=0){
        System.out.println("The temperature is above freezing.");
        } else if (temp<0) {
            System.out.println("It's freezing cold!");
        } 
       // print(temp);
   // }

    //    public static void print(int temp) {
        //2nd set of statements
        if ( temp>=30) {
            System.out.println("It's very hot. Wear light clothes and stay hydrated.");
        } else if (temp>=20 && temp<=29){
            System.out.println("The weather is warm. A t-shirt is fine.");
        } else if (temp<=-10){
            System.out.println("Extreme weather warning! Stay indoors if possible");
        } 
        //3rd possible statement
        if (temp<=-1 && temp>=-9){
            System.out.println("Wear a heavy coat, gloves and a hat.");
        }
       
    }

      
}