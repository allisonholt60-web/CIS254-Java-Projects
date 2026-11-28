public class Rational {
        private int numerator;
        private int denominator; 
    //constructor =special method which initializes object, name of constructor is same as name of class, constructors have no return type and no return value,
    // the keyword static is omitted
    
    public void setNumerator(int numerator){
      this.numerator=numerator;
      }
      public void setDenominator(int denominator){
      this.denominator=denominator;
      }
      public Rational(){
        this.numerator=0;
        this.denominator=1;
    }
    public String toString1(){
        return numerator +"/" +denominator;
    }
    public void printItAlready(){   
    String stringResult= toString1();
    System.out.println("The rational number is " +stringResult);    
     }
     //new constructor that takes 2 arguments and uses them to initialize the instance variables
    public void newInitializer(){
    this.numerator =9;
    this.denominator=10;
      System.out.println("The new numerator is " +numerator);
    }
    //write an instance variable called negate that reversses the sign of a rational number.  
    public void setNegate(){
        float negate=-1*(numerator/denominator);
        System.out.println("The new rational number is " +(numerator/denominator));
        System.out.println("The rational number with the opposite sign is " +negate);    
}
}


